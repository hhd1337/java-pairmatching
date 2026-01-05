package pairmatching.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class PairMatchResult {
    private Course course;
    private Level level;
    private String mission;

    private Pairs pairs;

    public PairMatchResult(Course course, Level level, String mission) {
        this.course = course;
        this.level = level;
        this.mission = mission;
        this.pairs = new Pairs();
    }

    public void generatePairs(List<Crew> crews) {
        List<Crew> shuffledCrew = Randoms.shuffle(crews);
        if (shuffledCrew.size() % 2 == 0) { // 크루원이 짝수이면
            for (int i = 0; i < shuffledCrew.size(); i = i + 2) {
                pairs.isPairMatched(crews.get(i), crews.get(i + 1), level);
                pairs.addPair(new Pair(crews.get(i), crews.get(i + 1), level));
            }
        }
        if (shuffledCrew.size() % 2 == 1) { // 크루원이 홀수이면
            int i;
            for (i = 0; i < shuffledCrew.size() - 3; i = i + 2) {
                pairs.isPairMatched(crews.get(i), crews.get(i + 1), level);
                pairs.addPair(new Pair(crews.get(i), crews.get(i + 1), level));
            }
            // 마지막 3인 페어로 묶음
            pairs.isPairMatched(crews.get(i), crews.get(i + 1), level);
            pairs.isPairMatched(crews.get(i + 1), crews.get(i + 2), level);
            pairs.isPairMatched(crews.get(i + 2), crews.get(i), level);

            pairs.addPair(new Pair(crews.get(i), crews.get(i + 1), crews.get(i + 2), level));
        }
    }

    public boolean equals(PairMatchResult inputResult) {
        return inputResult.course.equals(this.course) &&
                inputResult.level.equals(this.level) &&
                inputResult.mission.equals(this.mission);
    }

    public Course getCourse() {
        return this.course;
    }

    public Pairs getPairs() {
        return this.pairs;
    }
}
