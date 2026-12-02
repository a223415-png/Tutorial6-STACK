import java.util.ArrayDeque;
import java.util.Iterator;

public class UndoEditor {
    private ArrayDeque<String> textStack;  
    private ArrayDeque<String> undoStack;   

    public UndoEditor() {
        textStack = new ArrayDeque<String>();
        undoStack = new ArrayDeque<String>();
    }

   
    public void addText(String word) {
        textStack.push(word);
    }

   
    public String undo() {
        if (textStack.isEmpty())
            return null;
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }


    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(joinWords(undoStack));
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(joinWords(textStack));
    }

    
    private String joinWords(ArrayDeque<String> stack) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = stack.descendingIterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext())
                sb.append(" ");
        }
        return sb.toString();
    }
}
