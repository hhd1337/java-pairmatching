package pairmatching.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DelimiterParser {
    private static final String DELIMITER = ",";

    public List<String> parseProcessLevelMission(String input) {
        validateBlankAndNull(input);
        input = input.trim();
        String[] parts = input.split(DELIMITER);

        return new ArrayList<>(Arrays.asList(parts));
    }

    private static void validateBlankAndNull(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }
    }
}
