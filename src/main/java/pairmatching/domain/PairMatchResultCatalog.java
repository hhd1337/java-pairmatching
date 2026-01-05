package pairmatching.domain;

import java.util.ArrayList;
import java.util.List;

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

}
