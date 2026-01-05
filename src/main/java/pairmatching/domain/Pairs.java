package pairmatching.domain;

import java.util.ArrayList;
import java.util.List;

public class Pairs {
    private List<Pair> pairs;

    public Pairs() {
        this.pairs = new ArrayList<>();
    }

    public void addPair(Pair pair) {
        pairs.add(pair);
    }

    public void validPairNotMatched(String crew1, String crew2, Level level) {
        pairs.forEach(pair -> {
            List<String> crews = List.of(pair.crew1, pair.crew2);
            if (pair.crew3 != null) {
                crews = List.of(pair.crew1, pair.crew2, pair.crew3);
            }
            if (pair.level.equals(level) && crews.contains(crew1) && crews.contains(crew2)) {
                throw new IllegalArgumentException(
                        crew1 + "과 " + crew2 + "는 같은 레벨에서 이미 매칭된 적이 있습니다.");
            }
        });
    }

    public void addPairs(List<Pair> pairList) {
        pairList.forEach(this::addPair);
    }

    public List<Pair> getPairList() {
        return this.pairs;
    }
}
