package pairmatching.domain;

import java.util.Arrays;

public enum Menu {
    PAIR_MATCH("페어 매칭", "1"),
    PAIR_CHECK("페어 조회", "2"),
    PAIR_RESET("페어 초기화", "3"),
    QUIT("종료", "Q");


    private final String name;
    private final String symbol;

    Menu(String name, String symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public static Menu findBySymbol(String symbol) {
        return Arrays.stream(Menu.values())
                .filter(menu -> menu.symbol.equals(symbol))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("잘못된 형식을 입력하였습니다."));
    }

    public String getSymbol() {
        return this.symbol;
    }
}

