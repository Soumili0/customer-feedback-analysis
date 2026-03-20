import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FeedbackService service = new FeedbackService();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Feedback");
            System.out.println("2. View Summary");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter feedback: ");
                    String text = sc.nextLine();

                    System.out.print("Enter rating (1-5): ");
                    int rating = sc.nextInt();

                    service.addFeedback(text, rating);
                    break;

                case 2:
                    service.showSummary();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}