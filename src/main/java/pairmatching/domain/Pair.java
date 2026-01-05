package pairmatching.domain;

public class Pair {
    Crew crew1;
    Crew crew2;
    Crew crew3;
    Level level;

    public Pair(Crew crew1, Crew crew2, Level level) {
        this.crew1 = crew1;
        this.crew2 = crew2;
        this.crew3 = null;
        this.level = level;
    }

    public Pair(Crew crew1, Crew crew2, Crew crew3, Level level) {
        this.crew1 = crew1;
        this.crew2 = crew2;
        this.crew3 = crew3;
        this.level = level;
    }

}
