package pairmatching.domain;

public class Pair {
    String crew1;
    String crew2;
    String crew3;
    Level level;

    public Pair(String crew1, String crew2, Level level) {
        this.crew1 = crew1;
        this.crew2 = crew2;
        this.crew3 = null;
        this.level = level;
    }

    public Pair(String crew1, String crew2, String crew3, Level level) {
        this.crew1 = crew1;
        this.crew2 = crew2;
        this.crew3 = crew3;
        this.level = level;
    }

    public String getCrew1() {
        return crew1;
    }

    public String getCrew2() {
        return crew2;
    }

    public String getCrew3() {
        return crew3;
    }
}
