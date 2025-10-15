import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Note
{
    private String text;
    private LocalDateTime timestamp;

    public Note(String text)
    {
        this.text = text;
        this.timestamp = LocalDateTime.now();
    }

    public String formatNote()
    {
        String time = timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return "[" + time + "] " + text;
    }
}