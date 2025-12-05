package plugins;

import contract.IQuestionPlugin;
import java.util.Map;

public class AsciiArtPlugin implements IQuestionPlugin {

    @Override
    public String getQuestionType() {
        return "ASCII Art Challenge";
    }

    @Override
    public String renderQuestion(Map<String, Object> data) {
        String word = (String) data.get("word");
        // Simple pseudo-ASCII art generator for demo
        StringBuilder art = new StringBuilder();
        art.append("<pre>\n");
        art.append("  _    _ \n");
        art.append(" | |  | |      " + word + "\n");
        art.append(" | |__| | ___  _ __ ___  \n");
        art.append(" |  __  |/ _ \\| '_ ` _ \\ \n");
        art.append(" | |  | | (_) | | | | | |\n");
        art.append(" |_|  |_|\\___/|_| |_| |_|\n");
        art.append("</pre>\n");
        art.append("<p>Identify the word hidden in the art!</p>");

        return art.toString();
    }

    @Override
    public double autoGrade(Map<String, Object> data, String answer) {
        String correct = (String) data.get("word");
        return correct.equalsIgnoreCase(answer) ? 1.0 : 0.0;
    }
}
