package pairmatching.controller;

import java.util.List;
import pairmatching.domain.Course;
import pairmatching.domain.Crew;
import pairmatching.domain.Menu;
import pairmatching.domain.PairMatchResult;
import pairmatching.domain.PairMatchResultCatalog;
import pairmatching.io.FileReader;
import pairmatching.view.OutputView;

public class PairMatchingController {

    private final InputHandler inputHandler;
    private final OutputView outputView;

    public PairMatchingController(InputHandler inputHandler, OutputView outputView) {
        this.inputHandler = inputHandler;
        this.outputView = outputView;
    }

    public void process() {
        FileReader fileReader = new FileReader();
        List<Crew> backendCrews = fileReader.readBackEndCrews();
        List<Crew> frontEndCrews = fileReader.readFrontEndCrews();

        PairMatchResultCatalog pairMatchResultCatalog = new PairMatchResultCatalog();

        Menu menu;
        do {
            outputView.printMenuInputPrompt();
            menu = inputHandler.inputMenu();
            run(menu, pairMatchResultCatalog, backendCrews, frontEndCrews);
        } while (menu != Menu.QUIT);
    }

    private void run(Menu menu, PairMatchResultCatalog pairMatchResultCatalog, List<Crew> backendCrews,
                     List<Crew> frontEndCrews) {
        if (menu == Menu.PAIR_MATCH) {
            runPairMach(pairMatchResultCatalog, backendCrews, frontEndCrews);
        }
        if (menu == Menu.PAIR_CHECK) {
            runPairCheck(pairMatchResultCatalog);
        }
        if (menu == Menu.PAIR_RESET) {
            runPairReset(pairMatchResultCatalog);
        }
    }

    private void runPairReset(PairMatchResultCatalog pairMatchResultCatalog) {
        pairMatchResultCatalog.resetAllPairMatchResult();
    }

    private void runPairCheck(PairMatchResultCatalog pairMatchResultCatalog) {
        outputView.printProcessLevelMissionHeader();
        outputView.printProcessLevelMissionInputPrompt();
        PairMatchResult pairMatchResult = inputHandler.inputProcessLevelMissionForCheck(pairMatchResultCatalog);
        outputView.printPairMatchingResult(pairMatchResult.getPairs().getPairList());
    }

    private void runPairMach(PairMatchResultCatalog pairMatchResultCatalog, List<Crew> backendCrews,
                             List<Crew> frontEndCrews) {
        outputView.printProcessLevelMissionHeader();
        outputView.printProcessLevelMissionInputPrompt();

        PairMatchResult pairMatchResult = inputHandler.inputProcessLevelMission();

        if (pairMatchResultCatalog.isPairMatchResultExists(pairMatchResult)) {
            outputView.printPairMatchingExistsPrompt();
            pairMatchResult = inputHandler.inputRematchYesNo(pairMatchResult, backendCrews, frontEndCrews);
        }

        if (!pairMatchResultCatalog.isPairMatchResultExists(pairMatchResult)) {
            Course course = pairMatchResult.getCourse();
            if (course.equals(Course.BACKEND)) {
                pairMatchResult.generatePairsWith3Retry(backendCrews);
            }
            if (course.equals(Course.FRONTEND)) {
                pairMatchResult.generatePairsWith3Retry(frontEndCrews);
            }
            pairMatchResultCatalog.addPairMatchResult(pairMatchResult);

            outputView.printPairMatchingResult(pairMatchResult.getPairs().getPairList());
        }

    }

}
