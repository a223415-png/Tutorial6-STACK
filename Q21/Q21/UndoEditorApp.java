import java.util.Scanner;

public class UndoEditorApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (sc.hasNextLine()) {
            String word = sc.nextLine().trim();

            if (word.isEmpty())
                continue;
            if (word.equalsIgnoreCase("EXIT"))
                break;

            if (word.equalsIgnoreCase("UNDO")) {         // UNDO / Undo / undo
                if (editor.undo() == null)
                    System.out.println("Nothing to undo.");
            } else {
                editor.addText(word);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}
