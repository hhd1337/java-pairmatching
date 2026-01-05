package pairmatching.domain;

public class Pair {
    Crew crew1;
    Crew crew2;
    Crew crew3;

    public Pair(Crew crew1, Crew crew2) {
        this.crew1 = crew1;
        this.crew2 = crew2;
        this.crew3 = null;
    }

    public Pair(Crew crew1, Crew crew2, Crew crew3) {
        this.crew1 = crew1;
        this.crew2 = crew2;
        this.crew3 = crew3;
    }
}
