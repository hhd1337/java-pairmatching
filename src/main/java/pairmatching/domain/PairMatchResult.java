package pairmatching.domain;

import java.util.ArrayList;
import java.util.List;

public class PairMatchResult {
    private Course course;
    private Level level;
    private String mission;

    private List<Pair> pairs;

    public PairMatchResult(Course course, Level level, String mission) {
        this.course = course;
        this.level = level;
        this.mission = mission;
        this.pairs = new ArrayList<>();
    }

    public void generatePairs() {
        // pairs.add()

        // 다 만들고 반드시 PairMatchResultCatalog에 넣어 놓아야 함.
    }

    public boolean equals(PairMatchResult inputResult) {
        return inputResult.course.equals(this.course) &&
                inputResult.level.equals(this.level) &&
                inputResult.mission.equals(this.mission);
    }
}
