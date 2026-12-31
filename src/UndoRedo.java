
import java.util.Stack;

public class UndoRedo {

    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();

    public void saveState(String text) {
        undoStack.push(text);
        redoStack.clear();
    }

    public String undo(String currentText) {
        if (undoStack.isEmpty()) {
            return currentText;
        }

        redoStack.push(currentText);
        return undoStack.pop();
    }

    public String redo(String currentText) {
        if (redoStack.isEmpty()) {
            return currentText;
        }

        undoStack.push(currentText);
        return redoStack.pop();
    }
}
