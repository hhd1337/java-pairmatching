package pairmatching.view;

import java.util.List;
import java.util.Objects;
import pairmatching.domain.Level;
import pairmatching.domain.Pair;
import pairmatching.util.ErrorMessage;

public class OutputView {

    public void printErrorMessage(Exception exception) {
        System.out.println(ErrorMessage.PREFIX + exception.getMessage());
    }

    public void printMenuInputPrompt() {
        System.out.println("기능을 선택하세요.");
        System.out.println("1. 페어 매칭");
        System.out.println("2. 페어 조회");
        System.out.println("3. 페어 초기화");
        System.out.println("Q. 종료");
    }

    public void printProcessLevelMissionHeader() {
        System.out.println("#############################################");
        System.out.println("과정: 백엔드 | 프론트엔드");
        System.out.println("미션:");
        for (int i = 1; i <= 5; i++) {
            Level level = Level.findBySymbol(i);
            System.out.print("  - " + level.getName() + ": ");
            printLevelMissions(level.getMissionList());
            System.out.println();
        }
        System.out.println("############################################");
    }

    //- 레벨1: 자동차경주 | 로또 | 숫자야구게임
    public void printLevelMissions(List<String> missionList) {
        if (missionList == null) {
            return;
        }
        String LastMission = missionList.get(missionList.size() - 1);
        for (String mission : missionList) {
            System.out.print(mission);
            if (!Objects.equals(mission, LastMission)) {
                System.out.print(" | ");
            }
        }
    }

    public void printProcessLevelMissionInputPrompt() {
        System.out.println("과정, 레벨, 미션을 선택하세요.");
        System.out.println("ex) 백엔드, 레벨1, 자동차경주");
    }

    public void printPairMatchingExistsPrompt() {
        System.out.println("매칭 정보가 있습니다. 다시 매칭하시겠습니까?");
        System.out.println("네 | 아니오");
    }

    public void printPairMatchingResult(List<Pair> pairs) {
        System.out.println("페어 매칭 결과입니다.");
        for (Pair pair : pairs) {
            String crew1Name = pair.getCrew1();
            String crew2Name = pair.getCrew2();
            System.out.print(crew1Name + " : " + crew2Name);
            if (pair.getCrew3() != null) {
                System.out.print(" : " + pair.getCrew3());
            }
            System.out.println();
        }
    }


}
