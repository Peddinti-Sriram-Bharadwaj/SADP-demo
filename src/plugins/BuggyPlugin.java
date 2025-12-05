package plugins;

import contract.IQuestionPlugin;
import java.util.Map;

public class BuggyPlugin implements IQuestionPlugin {

    @Override
    public String getQuestionType() {
        return "Buggy Math (Hot-Fix Demo)";
    }

    @Override
    public String renderQuestion(Map<String, Object> data) {
        return "<h3>What is 2 + 2?</h3>";
    }

    @Override
    public double autoGrade(Map<String, Object> data, String answer) {
        // INTENTIONAL BUG: Returns 0.0 even if answer is correct
        // We will 'fix' this by recompiling and hot-swapping
        System.out.println("[BuggyPlugin] CRITICAL ERROR: Grading logic failed!");
        return 0.0;
    }
}
