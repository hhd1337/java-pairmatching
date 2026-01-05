package pairmatching.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;
import pairmatching.domain.Course;
import pairmatching.domain.Crew;

public class FileReader {
    private static final String BACK_FILE_NAME = "backend-crew.md";
    private static final String FRONT_FILE_NAME = "frontend-crew.md";

    // 백엔드 Crew 객체 리스트 반환
    public List<Crew> readBackEndCrews() {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(BACK_FILE_NAME);

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            List<Crew> rows = reader.lines()
                    .map(line -> new Crew(Course.BACKEND, line.trim()))
                    .collect(Collectors.toList());

            return rows;

        } catch (IOException e) {
            throw new IllegalArgumentException(BACK_FILE_NAME + "파일을 읽는 과정에서 오류가 발생했습니다.");
        }
    }

    // 프론트엔드 Crew 객체 리스트 반환
    public List<Crew> readFrontEndCrews() {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(FRONT_FILE_NAME);

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            List<Crew> rows = reader.lines()
                    .map(line -> new Crew(Course.FRONTEND, line.trim()))
                    .collect(Collectors.toList());
            
            return rows;

        } catch (IOException e) {
            throw new IllegalArgumentException(FRONT_FILE_NAME + "파일을 읽는 과정에서 오류가 발생했습니다.");
        }
    }
}
