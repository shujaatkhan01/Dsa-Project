import java.util.Stack;

public class UndoRedoManager {

    private Stack<String> undoStack;
    private Stack<String> redoStack;

    public UndoRedoManager() {
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    public void saveState(String text) {

        if (undoStack.isEmpty() ||
                !undoStack.peek().equals(text)) {

            undoStack.push(text);
        }
    }

    public String undo() {

        if (undoStack.size() > 1) {

            String current = undoStack.pop();

            redoStack.push(current);

            return undoStack.peek();
        }

        return undoStack.isEmpty()
                ? ""
                : undoStack.peek();
    }

    public String redo() {

        if (!redoStack.isEmpty()) {

            String text = redoStack.pop();

            undoStack.push(text);

            return text;
        }

        return undoStack.isEmpty()
                ? ""
                : undoStack.peek();
    }
}