import javax.swing.*;

public class UI {

    // Uses a Question object: displays its text and returns yesBias or noBias directly
    public static String questionPrompt(Question q) {
        String[] options = { "Yes", "No" };
        int choice = JOptionPane.showOptionDialog(
            null,
            q.getFullQuestion(),
            q.getQuestionType(),
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            null
        );

        if (choice == JOptionPane.YES_OPTION) {
            return q.getYesBias();
        } else if (choice == JOptionPane.NO_OPTION) {
            return q.getNoBias();
        } else {
            return null;
        }
    }

    // Overload for plain String Yes/No prompts
    public static String questionPrompt(String prompt) {
        String[] options = { "Yes", "No" };
        int choice = JOptionPane.showOptionDialog(
            null,
            prompt,
            "Question",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            null
        );

        if (choice == JOptionPane.YES_OPTION) {
            return "YES";
        } else if (choice == JOptionPane.NO_OPTION) {
            return "NO";
        } else {
            return null;
        }
    }

    public static String fieldPrompt(String prompt) {
        return JOptionPane.showInputDialog(
            null,
            prompt,
            "Input",
            JOptionPane.PLAIN_MESSAGE
        );
    }

    public static String normalPrompt(String prompt) {
        JOptionPane.showMessageDialog(
            null,
            prompt,
            "Information",
            JOptionPane.INFORMATION_MESSAGE
        );
        return null;
    }
}
