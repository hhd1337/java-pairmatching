package pairmatching.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PairMatchResultCatalog {
    private List<PairMatchResult> pairMatchResultList;

    public PairMatchResultCatalog() {
        this.pairMatchResultList = new ArrayList<>();
    }

    public boolean isPairMatchResultExists(PairMatchResult inputResult) {
        if (pairMatchResultList == null) {
            return false;
        }
        return pairMatchResultList.stream()
                .anyMatch(pairMatchResult -> pairMatchResult.equals(inputResult));
    }

    public void addPairMatchResult(PairMatchResult result) {
        if (!isPairMatchResultExists(result)) {
            pairMatchResultList.add(result);
        }
    }

    public PairMatchResult findPairMatchResult(Course course, Level level, String mission) {
        return pairMatchResultList.stream()
                .filter(pairMatchResult -> pairMatchResult.getCourse() == course &&
                        pairMatchResult.getLevel() == level &&
                        Objects.equals(pairMatchResult.getMission(), mission))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("해당 과정, 레벨, 미션의 페어매칭 결과가 없습니다."));
    }

    public void resetAllPairMatchResult() {
        pairMatchResultList.clear();
    }

}
