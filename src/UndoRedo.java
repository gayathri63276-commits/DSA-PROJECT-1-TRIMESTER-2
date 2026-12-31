

import java.util.Stack;

public class UndoRedo {

    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();

    public void saveState(String text) {
        undoStack.push(text);
        redoStack.clear();
    }

    public String undo() {
        if (!undoStack.isEmpty()) {
            return undoStack.pop();
        }
        return "";
    }

    public void redo(String text) {
        redoStack.push(text);
    }
}
