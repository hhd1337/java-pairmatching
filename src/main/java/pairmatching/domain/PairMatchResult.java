package pairmatching.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

    public void generatePairsWith3Retry(List<Crew> crews) {
        int count = 0;
        while (count < 3) {
            try {
                generatePairs(crews);
                return;
            } catch (IllegalArgumentException e) {
                count++;
            }
        }
        throw new IllegalArgumentException("[ERROR] 페어 매칭에 실패했습니다.");
    }

    private void generatePairs(List<Crew> crews) {
        List<String> crewNames = crews.stream().map(Crew::getName).collect(Collectors.toList());
        List<String> shuffledCrew = Randoms.shuffle(crewNames);
        List<Pair> tempPairs = new ArrayList<>();
        if (shuffledCrew.size() % 2 == 0) { // 크루원이 짝수이면
            for (int i = 0; i < shuffledCrew.size(); i = i + 2) {
                pairs.validPairNotMatched(shuffledCrew.get(i), shuffledCrew.get(i + 1), level);
                tempPairs.add(new Pair(shuffledCrew.get(i), shuffledCrew.get(i + 1), level));
            }
            pairs.addPairs(tempPairs);
        }
        if (shuffledCrew.size() % 2 == 1) { // 크루원이 홀수이면
            int i;
            for (i = 0; i < shuffledCrew.size() - 3; i = i + 2) {
                pairs.validPairNotMatched(shuffledCrew.get(i), shuffledCrew.get(i + 1), level);
                tempPairs.add(new Pair(shuffledCrew.get(i), shuffledCrew.get(i + 1), level));
            }
            // 마지막 3인 페어로 묶음
            pairs.validPairNotMatched(shuffledCrew.get(i), shuffledCrew.get(i + 1), level);
            pairs.validPairNotMatched(shuffledCrew.get(i + 1), shuffledCrew.get(i + 2), level);
            pairs.validPairNotMatched(shuffledCrew.get(i + 2), shuffledCrew.get(i), level);

            tempPairs.add(new Pair(shuffledCrew.get(i), shuffledCrew.get(i + 1), shuffledCrew.get(i + 2), level));
            pairs.addPairs(tempPairs);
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

    public Level getLevel() {
        return this.level;
    }

    public String getMission() {
        return this.mission;
    }

    public Pairs getPairs() {
        return this.pairs;
    }
}