
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TextEditor editor = new TextEditor();
        UndoRedo history = new UndoRedo();

        System.out.println("===== Welcome to NoteNest =====");

        // We will add the menu operations here next.

        sc.close();
    }
}

