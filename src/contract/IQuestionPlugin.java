package contract;

import java.util.Map;

public interface IQuestionPlugin {
    String getQuestionType();
    String renderQuestion(Map<String, Object> data);
    double autoGrade(Map<String, Object> data, String answer);
}
