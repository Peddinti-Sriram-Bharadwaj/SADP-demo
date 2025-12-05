package plugins;

import contract.IQuestionPlugin;
import java.util.Map;
import java.util.List;

public class McqPlugin implements IQuestionPlugin {

    @Override
    public String getQuestionType() {
        return "MCQ";
    }

    @Override
    public String renderQuestion(Map<String, Object> data) {
        String question = (String) data.get("question");
        List<String> options = (List<String>) data.get("options");
        
        StringBuilder html = new StringBuilder();
        html.append("<div class='mcq-question'>\n");
        html.append("  <h3>").append(question).append("</h3>\n");
        html.append("  <form>\n");
        
        for (int i = 0; i < options.size(); i++) {
            String opt = options.get(i);
            html.append("    <input type='radio' name='answer' value='").append(opt).append("'> ")
                .append(opt).append("<br>\n");
        }
        
        html.append("  </form>\n");
        html.append("</div>");
        return html.toString();
    }

    @Override
    public double autoGrade(Map<String, Object> data, String answer) {
        String correctAnswer = (String) data.get("correctAnswer");
        if (correctAnswer != null && correctAnswer.equalsIgnoreCase(answer)) {
            return 1.0;
        }
        return 0.0;
    }
}
