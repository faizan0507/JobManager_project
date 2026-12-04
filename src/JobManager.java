import java.util.Scanner;
public class JobManager {

    static Scanner input = new Scanner(System.in);
    static final int MAX = 100;
    static String[] titles = new String[MAX];
    static String[] descriptions = new String[MAX];
    static String[] dueDates = new String[MAX];
    static String[] statuses = new String[MAX];
    static int count = 0;

    public static void main (String[] args) {
        int choice;
        do {
            showMenu();
            System.out.print("\nEnter your choice: ");
            choice = Integer.parseInt(input.nextLine().trim());

            switch(choice) {
                case 1:
                    addJob();
                    break;
                case 2:
                    viewJobs();
                    break;
                case 3:
                    searchJob();
                    break;
                case 4:
                    updateJob();
                    break;
                case 5:
                    deleteJob();
                    break;
                case 6:
                    jobSummary();
                    break;
                case 0:
                    System.out.println("\nThank you for using our program :)");
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        }while(choice != 0);
    }

    static void showMenu() {
        System.out.println("\n==== Job Manager ====\n");
        System.out.println("1. Add Job");
        System.out.println("2. View Jobs");
        System.out.println("3. Search Job");
        System.out.println("4. Update Job Status");
        System.out.println("5. Delete Job");
        System.out.println("6. Job Summary");
        System.out.println("0. Exit");
    }
    static void addJob() {}
    static void viewJobs() {}
    static void searchJob() {}
    static void updateJob() {}
    static void deleteJob() {
        if (count == 0) {
            System.out.println("No jobs available to delete.");
            return;
        }
        System.out.print("Enter Job ID to delete: ");

        if (!input.hasNextInt()) {
            System.out.println("Please enter a valid whole number.");
            input.nextLine();
            return;
        }

        int requestedId = input.nextInt();
        input.nextLine();

        System.out.println("Selected Job ID: " + requestedId);
    }
    static void jobSummary() {
        int pending = 0;
        int inProgress = 0;
        int completed = 0;

        for (int i=0; i<count; i++) {
            if ("Pending".equals(statuses[i])) {
                pending++;
            } else if ("In Progress".equals(statuses[i])) {
                inProgress++;
            } else if ("Completed".equals(statuses[i])) {
                completed++;
            }
        }

        System.out.println("\nJOB SUMMARY");
        System.out.println("Total jobs: " + count);
        System.out.println("Pending: " + pending);
        System.out.println("In Progress: " + inProgress);
        System.out.println("Completed: " + completed);
        }
    }