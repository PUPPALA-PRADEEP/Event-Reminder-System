import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class ReminderManager {

    private final List<Event> eventList;
    private static final String FILE_NAME = "events.dat";

    public ReminderManager() {
        eventList = loadEvents();
    }

    public void addEvent(String title, String description, LocalDate date) {
        eventList.add(new Event(title, description, date));
        sortEvents();
        saveEvents();
        System.out.println("Event Added Successfully ✅");
    }

    public void viewEvents() {
        if (eventList.isEmpty()) {
            System.out.println("No Events Available.");
            return;
        }

        for (int i = 0; i < eventList.size(); i++) {
            System.out.println("\nIndex: " + i);
            System.out.println(eventList.get(i));
        }
    }

    public void deleteEvent(int index) {
        if (eventList.isEmpty() || index < 0 || index >= eventList.size()) {
            System.out.println("Invalid Index ❌");
            return;
        }

        eventList.remove(index);
        saveEvents();
        System.out.println("Event Deleted Successfully ✅");
    }

    public void markEventCompleted(int index) {
        if (eventList.isEmpty() || index < 0 || index >= eventList.size()) {
            System.out.println("Invalid Index ❌");
            return;
        }

        eventList.get(index).markCompleted();
        saveEvents();
        System.out.println("Event Marked Completed ✅");
    }

    public void showOccurredEvents() {
        boolean found = false;

        for (Event event : eventList) {
            if (event.getDate().isBefore(LocalDate.now())) {
                System.out.println("\n" + event);
                found = true;
            }
        }

        if (!found)
            System.out.println("No Occurred Events.");
    }

    public void showUpcomingEvents() {
        boolean found = false;

        for (Event event : eventList) {
            if (event.getDate().isAfter(LocalDate.now()) && !event.isCompleted()) {
                System.out.println("\n" + event);
                found = true;
            }
        }

        if (!found)
            System.out.println("No Upcoming Events.");
    }

    private void sortEvents() {
        eventList.sort(Comparator.comparing(Event::getDate));
    }

    // ⭐ SAVE EVENTS
    private void saveEvents() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(eventList);
        } catch (IOException e) {
            System.out.println("Error Saving Events ❌");
        }
    }

    // ⭐ LOAD EVENTS
    private List<Event> loadEvents() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Event>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}