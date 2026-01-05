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

    public boolean isPairMatched(Crew crew1, Crew crew2, Level level) {
        return pairs.stream()
                .anyMatch(pair -> {
                    List<Crew> crews = List.of(pair.crew1, pair.crew2, pair.crew3);
                    return pair.level.equals(level) && crews.contains(crew1) && crews.contains(crew2);
                });
    }
}
