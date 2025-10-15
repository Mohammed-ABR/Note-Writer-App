import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        NoteManager manager = new NoteManager();
        int choice;

        do
        {
            System.out.println("\n=== Note Writer App ===");
            System.out.println("1. Write a new note");
            System.out.println("2. View all notes");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice)
            {
                case 1 ->
                {
                    System.out.print("Enter your note: ");
                    String text = scanner.nextLine();
                    Note note = new Note(text);
                    manager.saveNote(note);
                }
                case 2 -> manager.showNotes();
                case 3 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid option, try again.");
            }
        }
        while (choice != 3);

        scanner.close();
    }
}