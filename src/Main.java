
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Welcome to NoteNest =====");
        System.out.println("1. Insert Text");
        System.out.println("2. Display Text");
        System.out.println("3. Search Text");
        System.out.println("4. Clear Text");
        System.out.println("5. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.println("You selected option: " + choice);

        sc.close();
    }
}
