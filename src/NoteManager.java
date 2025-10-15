import java.io.*;

public class NoteManager
{
    private static final String FILE_NAME = "notes.txt";

    public void saveNote(Note note)
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true)))
        {
            writer.write(note.formatNote());
            writer.newLine();
            writer.newLine();
            System.out.println(" Note saved successfully!");
        }
        catch (IOException e)
        {
            System.out.println(" Error saving note: " + e.getMessage());
        }
    }

    public void showNotes()
    {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME)))
        {
            String line;
            boolean empty = true;
            System.out.println("\n=== All Notes ===");
            while ((line = reader.readLine()) != null)
            {
                System.out.println(line);
                empty = false;
            }
            if (empty)
            {
                System.out.println("(No notes found yet.)");
            }
        } catch (FileNotFoundException e)
        {
            System.out.println(" No notes file found yet. Try adding a note first.");
        } catch (IOException e)
        {
            System.out.println(" Error reading notes: " + e.getMessage());
        }
    }
}