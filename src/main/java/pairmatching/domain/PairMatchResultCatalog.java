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

}
