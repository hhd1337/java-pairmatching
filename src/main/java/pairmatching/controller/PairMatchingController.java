package pairmatching.controller;

import java.util.List;
import pairmatching.domain.Crew;
import pairmatching.domain.Menu;
import pairmatching.domain.PairMachResult;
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

        Menu menu;
        do {
            outputView.printMenuInputPrompt();
            menu = inputHandler.inputMenu();
            run(menu);
        } while (menu != Menu.QUIT);
    }

    private void run(Menu menu) {
        if (menu == Menu.PAIR_MATCH) {
            runPairMach();
        }
        if (menu == Menu.PAIR_CHECK) {
            // runPairCheck();
        }
        if (menu == Menu.PAIR_RESET) {
            // runPairReset();
        }
    }

    private void runPairMach() {
        outputView.printProcessLevelMissionHeader();
        outputView.printProcessLevelMissionInputPrompt();

        PairMachResult pairMachResult = inputHandler.inputProcessLevelMission();
        pairMachResult.generatePairs();

    
    }

}
