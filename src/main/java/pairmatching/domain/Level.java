package pairmatching.domain;

import java.util.Arrays;
import java.util.List;

public enum Level {
    LEVEL1(1, "레벨1", List.of("자동차경주", "로또", "숫자야구게임")),
    LEVEL2(2, "레벨2", List.of("장바구니", "결제", "지하철노선도")),
    LEVEL3(3, "레벨3", null),
    LEVEL4(4, "레벨4", List.of("성능개선", "배포")),
    LEVEL5(5, "레벨5", null);

    private int symbol;
    private String name;
    private List<String> missionList;

    Level(int symbol, String name, List<String> missionList) {
        this.symbol = symbol;
        this.name = name;
        this.missionList = missionList;
    }

    public static Level findBySymbol(int symbol) {
        return Arrays.stream(Level.values())
                .filter(level -> level.symbol == symbol)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("잘못된 형식을 입력하였습니다."));
    }

    public static Level findByName(String name) {
        return Arrays.stream(Level.values())
                .filter(level -> level.name.equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("해당 이름을 가진 Level이 없습니다."));
    }

    public static String validateMission(Level level, String mission) {
        if (!level.missionList.contains(mission)) {
            throw new IllegalArgumentException("해당 레벨에 존재하지 않는 미션입니다.");
        }
        return mission;
    }

    public List<String> getMissionList() {
        return this.missionList;
    }

    public String getName() {
        return this.name;
    }

}
