package pairmatching.view;

import pairmatching.util.ErrorMessage;

public class OutputView {

    public void printErrorMessage(Exception exception) {
        System.out.println(ErrorMessage.PREFIX + exception.getMessage());
    }

//    public void printProcessLevelMissionInputPrompt(Exception exception) {
//        System.out.println("과정, 레벨, 미션을 선택하세요.");
//        System.out.println("ex) 백엔드, 레벨1, 자동차경주");
//    }

    public void printMenuInputPrompt() {
        System.out.println("기능을 선택하세요.");
        System.out.println("1. 페어 매칭");
        System.out.println("2. 페어 조회");
        System.out.println("3. 페어 초기화");
        System.out.println("Q. 종료");
    }

}
