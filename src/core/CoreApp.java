package core;

import contract.IQuestionPlugin;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.ArrayList;

public class CoreApp {
    private static final String PLUGIN_DIR = "dist/plugins";
    private static List<IQuestionPlugin> loadedPlugins = new ArrayList<>();
    private static PluginManager pluginManager = new PluginManager(PLUGIN_DIR);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initial load
        reloadPlugins();

        while (true) {
            System.out.println("\n=== Question Bank Core ===");
            System.out.println("[1] Reload Plugins");
            System.out.println("[2] Create Item");
            System.out.println("[3] Exit");
            System.out.print("Select option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    reloadPlugins();
                    break;
                case "2":
                    createItem(scanner);
                    break;
                case "3":
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void reloadPlugins() {
        System.out.println("Scanning for plugins in " + PLUGIN_DIR + "...");
        loadedPlugins = pluginManager.loadPlugins();
        System.out.println("Total plugins loaded: " + loadedPlugins.size());
        for (IQuestionPlugin p : loadedPlugins) {
            System.out.println(" - " + p.getQuestionType() + " (" + p.getClass().getName() + ")");
        }
    }

    private static void createItem(Scanner scanner) {
        if (loadedPlugins.isEmpty()) {
            System.out.println("No plugins loaded! Please add JARs to " + PLUGIN_DIR + " and reload.");
            return;
        }

        System.out.println("Select Question Type:");
        for (int i = 0; i < loadedPlugins.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + loadedPlugins.get(i).getQuestionType());
        }

        System.out.print("Choice: ");
        int typeIdx;
        try {
            typeIdx = Integer.parseInt(scanner.nextLine()) - 1;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
            return;
        }

        if (typeIdx < 0 || typeIdx >= loadedPlugins.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        IQuestionPlugin selectedPlugin = loadedPlugins.get(typeIdx);
        System.out.println("Creating " + selectedPlugin.getQuestionType() + " question...");

        // Mock data creation for demo purposes
        Map<String, Object> data = new HashMap<>();
        System.out.print("Enter Question Text: ");
        data.put("question", scanner.nextLine());

        if (selectedPlugin.getQuestionType().equals("MCQ")) {
            List<String> options = new ArrayList<>();
            System.out.print("Enter Option A: ");
            options.add(scanner.nextLine());
            System.out.print("Enter Option B: ");
            options.add(scanner.nextLine());
            data.put("options", options);
            System.out.print("Enter Correct Answer (exact string): ");
            data.put("correctAnswer", scanner.nextLine());
        } else if (selectedPlugin.getQuestionType().equals("Math")) {
            System.out.print("Enter LaTeX Formula: ");
            data.put("formula", scanner.nextLine());
            System.out.print("Enter Numeric Answer: ");
            data.put("correctAnswer", Double.parseDouble(scanner.nextLine()));
        } else if (selectedPlugin.getQuestionType().equals("ASCII Art Challenge")) {
            // The question text is already captured in 'question'
            // But the plugin expects 'word' for the art generation and grading
            // We'll use the question text as the word if not specified,
            // but let's be explicit for the demo.
            System.out.print("Enter Word to Hide: ");
            String word = scanner.nextLine();
            data.put("word", word);
        }

        System.out.println("\n--- Rendered Output ---");
        System.out.println(selectedPlugin.renderQuestion(data));

        System.out.println("\n--- Grading Test ---");
        System.out.print("Enter student answer to test grading: ");
        String studentAns = scanner.nextLine();
        double score = selectedPlugin.autoGrade(data, studentAns);
        System.out.println("Score: " + score);
    }
}
