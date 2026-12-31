
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TextEditor editor = new TextEditor();
        UndoRedo history = new UndoRedo();

        int choice;

        do {
            System.out.println("\n===== Welcome to NoteNest =====");
            System.out.println("1. Insert Text");
            System.out.println("2. Display Text");
            System.out.println("3. Search Text");
            System.out.println("4. Clear Text");
            System.out.println("5. Show Text Length");
            System.out.println("6. Undo");
            System.out.println("7. Redo");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter text: ");
                    String input = sc.nextLine();
                    history.saveState(editor.getText());
                    editor.insertText(input);
                    break;

                case 2:
                    editor.displayText();
                    break;

                case 3:
                    System.out.print("Enter word to search: ");
                    String word = sc.nextLine();
                    System.out.println(editor.searchText(word)
                            ? "Word found!" : "Word not found!");
                    break;

                case 4:
                    history.saveState(editor.getText());
                    editor.clearText();
                    System.out.println("Text cleared!");
                    break;

                case 5:
                    System.out.println("Text length: " + editor.getTextLength());
                    break;

                case 6:
                    editor.setText(history.undo(editor.getText()));
                    System.out.println("Undo completed!");
                    break;

                case 7:
                    editor.setText(history.redo(editor.getText()));
                    System.out.println("Redo completed!");
                    break;

                case 8:
                    System.out.println("Thank you for using NoteNest!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
