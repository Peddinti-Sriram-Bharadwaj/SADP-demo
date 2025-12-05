package plugins;

import contract.IQuestionPlugin;
import java.util.Map;

public class FixedPlugin implements IQuestionPlugin {

    @Override
    public String getQuestionType() {
        return "Buggy Math (Hot-Fix Demo)";
    }

    @Override
    public String renderQuestion(Map<String, Object> data) {
        return "<h3>What is 2 + 2? (PATCHED)</h3>";
    }

    @Override
    public double autoGrade(Map<String, Object> data, String answer) {
        // FIXED: Correctly checks the answer
        try {
            int val = Integer.parseInt(answer.trim());
            return (val == 4) ? 1.0 : 0.0;
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
