package pairmatching.controller;


import java.util.List;
import pairmatching.converter.StringToMenuConverter;
import pairmatching.domain.Course;
import pairmatching.domain.Crew;
import pairmatching.domain.Level;
import pairmatching.domain.Menu;
import pairmatching.domain.PairMatchResult;
import pairmatching.domain.PairMatchResultCatalog;
import pairmatching.util.DelimiterParser;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

public class InputHandler {

    private final InputView inputView;
    private final IteratorInputTemplate inputTemplate;

    public InputHandler(InputView inputView, IteratorInputTemplate iteratorInputTemplate) {
        this.inputView = inputView;
        this.inputTemplate = iteratorInputTemplate;
    }

    public Menu inputMenu() {
        StringToMenuConverter converter = new StringToMenuConverter();
        return inputTemplate.execute(
                inputView::inputMenu,
                value -> {
                    value = value.trim();
                    return converter.convert(value);
                }
        );
    }

    public PairMatchResult inputProcessLevelMission() {
        DelimiterParser parser = new DelimiterParser();
        return inputTemplate.execute(
                inputView::inputProcessLevelMission,
                value -> {
                    value = value.trim();
                    // parse
                    List<String> parsedParts = parser.parseProcessLevelMission(value);
                    // validate
                    validatePairMachingKeys(parsedParts);

                    Course course = Course.findCourseByName(parsedParts.get(0).trim());
                    Level level = Level.findByName(parsedParts.get(1).trim());
                    String mission = Level.validateMission(level, parsedParts.get(2).trim());

                    return new PairMatchResult(course, level, mission);
                }
        );
    }

    public PairMatchResult inputProcessLevelMissionForCheck(PairMatchResultCatalog pairMatchResultCatalog) {
        DelimiterParser parser = new DelimiterParser();
        return inputTemplate.execute(
                inputView::inputProcessLevelMissionForCheck,
                value -> {
                    value = value.trim();
                    // parse
                    List<String> parsedParts = parser.parseProcessLevelMission(value);
                    // validate
                    validatePairMachingKeys(parsedParts);

                    Course course = Course.findCourseByName(parsedParts.get(0).trim());
                    Level level = Level.findByName(parsedParts.get(1).trim());
                    String mission = Level.validateMission(level, parsedParts.get(2).trim());

                    return pairMatchResultCatalog.findPairMatchResult(course, level, mission);
                }
        );
    }

    public PairMatchResult inputRematchYesNo(PairMatchResult inputResult, List<Crew> backendCrews,
                                             List<Crew> frontEndCrews) {
        return inputTemplate.execute(
                inputView::inputRematchYesNo,
                value -> {
                    value = value.trim();
                    validateYesNoInput(value);
                    if (value.equals("네")) {
                        if (inputResult.getCourse().equals(Course.BACKEND)) {
                            inputResult.generatePairsWith3Retry(backendCrews);
                        }
                        if (inputResult.getCourse().equals(Course.FRONTEND)) {
                            inputResult.generatePairsWith3Retry(frontEndCrews);
                        }
                        // TODO : 페어매칭 결과 출력해야 함.
                        OutputView outputView = new OutputView();
                        outputView.printPairMatchingResult(inputResult.getPairs().getPairList());

                        return inputResult;
                    }
                    return inputResult;
                }
        );
    }

    private void validateYesNoInput(String value) {
        if (value.equals("네") || value.equals("아니오")) {
            return;
        }
        throw new IllegalArgumentException("네 혹은 아니오 로만 답해주세요");
    }

    private void validatePairMachingKeys(List<String> parsedParts) {
        // 예외) 입력 파싱 후 요소 개수가 3개가 아닐 경우
        if (parsedParts.size() != 3) {
            throw new IllegalArgumentException("과정, 레벨, 미션 총 3개 요소를 , 로 구분하여 입력해주세요.");
        }
    }

}