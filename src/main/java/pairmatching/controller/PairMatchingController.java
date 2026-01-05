package pairmatching.controller;

import java.util.List;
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
            run(menu, pairMatchResultCatalog);
        } while (menu != Menu.QUIT);
    }

    private void run(Menu menu, PairMatchResultCatalog pairMatchResultCatalog) {
        if (menu == Menu.PAIR_MATCH) {
            runPairMach(pairMatchResultCatalog);
        }
        if (menu == Menu.PAIR_CHECK) {
            // runPairCheck();
        }
        if (menu == Menu.PAIR_RESET) {
            // runPairReset();
        }
    }

    private void runPairMach(PairMatchResultCatalog pairMatchResultCatalog) {
        outputView.printProcessLevelMissionHeader();
        outputView.printProcessLevelMissionInputPrompt();

        PairMatchResult pairMatchResult = inputHandler.inputProcessLevelMission();

        // 만약 이미 페어매칭결과가 존재하면
        if (pairMatchResultCatalog.isPairMatchResultExists(pairMatchResult)) {
            // 매칭 정보 있습니다. 다시 매칭하시겠습니까?
            outputView.printPairMatchingExistsPrompt();
            // 네 아니오 입력 받아서 pairMatchResult 다시 받음
            // 아니오 했으면 그냥 끝인데, 네 했으면 카탈로그 안의 pairMatchResult가 수정되는건가?
            pairMatchResult = inputHandler.inputRematchYesNo(pairMatchResult);
        }

        // 만약 해당 페어매칭결과가 카탈로그에 없다면
        if (pairMatchResultCatalog.isPairMatchResultExists(pairMatchResult)) {
            pairMatchResult.generatePairs();
            pairMatchResultCatalog.addPairMatchResult(pairMatchResult);

            // TODO: 페어매칭 결과 출력 (이미존재시 "네" 입력해서 재매칭 했을때, 이미존재 안할때)

        }

    }

}
