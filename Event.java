import java.io.Serializable;
import java.time.LocalDate;

public class Event implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String title;
    private final String description;
    private final LocalDate date;
    private boolean isCompleted;

    public Event(String title, String description, LocalDate date) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.isCompleted = false;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getDate() { return date; }
    public boolean isCompleted() { return isCompleted; }

    public void markCompleted() {
        isCompleted = true;
    }

    @Override
    public String toString() {
        return "Title: " + title +
               "\nDescription: " + description +
               "\nDate: " + date +
               "\nCompleted: " + isCompleted;
    }
}