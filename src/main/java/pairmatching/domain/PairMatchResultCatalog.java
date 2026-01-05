package pairmatching.domain;

import java.util.List;

public class PairMatchResultCatalog {
    private List<PairMatchResult> pairMatchResultList;

    public boolean isPairMatchResultExists(PairMatchResult inputResult) {
        return pairMatchResultList.stream()
                .anyMatch(pairMatchResult -> pairMatchResult.equals(inputResult));
    }

    public void addPairMatchResult(PairMatchResult result) {
        if (!isPairMatchResultExists(result)) {
            pairMatchResultList.add(result);
        }
    }

    // 같은 레벨에서 이미 페어를 맺은 크루가 있는지 전체 검사
    public void validatePairs(List<Pair> pairs) {
        pairs.stream().anyMatch(pair -> {

            return false;
        });
    }

}
