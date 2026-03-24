import java.time.LocalDate;
import java.util.Scanner;

public class Executor {

    public static void main(String[] args) {

        ReminderManager manager = new ReminderManager();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== EVENT REMINDER MENU =====");
            System.out.println("1. Add Event");
            System.out.println("2. View Events");
            System.out.println("3. Delete Event");
            System.out.println("4. Mark Event Completed");
            System.out.println("5. Show Occurred Events");
            System.out.println("6. Show Upcoming Events");
            System.out.println("7. Exit");

            // ✅ Safe input handling
            if (!sc.hasNextInt()) {
                System.out.println("Invalid Input ❌ Enter a number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Description: ");
                        String description = sc.nextLine();

                        System.out.print("Enter Date (YYYY-MM-DD): ");
                        LocalDate date = LocalDate.parse(sc.nextLine());

                        manager.addEvent(title, description, date);

                    } catch (Exception e) {
                        System.out.println("Invalid Date Format ❌");
                    }
                    break;

                case 2:
                    manager.viewEvents();
                    break;

                case 3:
                    System.out.print("Enter Event Index to Delete: ");
                    if (sc.hasNextInt())
                        manager.deleteEvent(sc.nextInt());
                    else
                        System.out.println("Invalid Index ❌");

                    sc.nextLine();
                    break;

                case 4:
                    System.out.print("Enter Event Index to Mark Completed: ");
                    if (sc.hasNextInt())
                        manager.markEventCompleted(sc.nextInt());
                    else
                        System.out.println("Invalid Index ❌");

                    sc.nextLine();
                    break;

                case 5:
                    manager.showOccurredEvents();
                    break;

                case 6:
                    manager.showUpcomingEvents();
                    break;

                case 7:
                    System.out.println("Exiting Program ✅");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice ❌");
            }
        }
    }
}