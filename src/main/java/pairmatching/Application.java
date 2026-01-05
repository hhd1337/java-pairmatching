package pairmatching;

import pairmatching.controller.PairMatchingController;

public class Application {
    public static void main(String[] args) {
        PairMatchingConfig pairMatchingConfig = new PairMatchingConfig();
        PairMatchingController pairMatchingController = pairMatchingConfig.pairMatchingController();
        pairMatchingController.process();
    }
}
