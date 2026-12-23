import javax.swing.*;

public class ExampleWrapperMethod{
    // Notice that this is a static method
    public static String questionPrompt(String[] options, String question, String expectYes, String expectNo){
        // JOptionPane.showOptionDialog() returns an integer based on the user's selection.
        int choice = JOptionPane.showOptionDialog(
                null,
                question,
                "Question",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                null
        );

        // Based on the integer stored in choice, it will return a different String.
        // This one will return the variable expectYes (From method's parameter).
        if(choice == JOptionPane.YES_OPTION){
            return expectYes;
        }
        // This one will return the variable expectNo (From method's parameter).
        else if(choice == JOptionPane.NO_OPTION){
            return expectNo;
        }
        // This is an edge-case, but usually unreachable.
        else{
            return null;
        }
    }
}
