package plugins;

import contract.IQuestionPlugin;
import java.util.Map;

public class MathPlugin implements IQuestionPlugin {

    @Override
    public String getQuestionType() {
        return "Math";
    }

    @Override
    public String renderQuestion(Map<String, Object> data) {
        String question = (String) data.get("question");
        String formula = (String) data.get("formula"); // LaTeX formula
        
        return "<div class='math-question'>\n" +
               "  <h3>" + question + "</h3>\n" +
               "  <p>$$ " + formula + " $$</p>\n" +
               "  <input type='text' name='answer' placeholder='Enter numeric answer'>\n" +
               "</div>";
    }

    @Override
    public double autoGrade(Map<String, Object> data, String answer) {
        try {
            double studentVal = Double.parseDouble(answer);
            double correctVal = ((Number) data.get("correctAnswer")).doubleValue();
            double tolerance = 0.01;
            
            if (Math.abs(studentVal - correctVal) <= tolerance) {
                return 1.0;
            }
        } catch (NumberFormatException | NullPointerException e) {
            return 0.0;
        }
        return 0.0;
    }
}
