import java.util.Scanner;
public class JobManager {

    static Scanner input = new Scanner(System.in);
    static String[] titles = new String[100];
    static String[] descriptions = new String[100];
    static String[] dates = new String[100];
    static String[] statuses = new String[100];
    static int jobCount = 0;

    // Don't do any change in class. Write code in your own assigned methods.
    // If  you want any change ask me (Faizan) for the changing in class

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
    static String askForText(String message) {
        String text="";
        while(text.isEmpty()){
            System.out.print(message);
            text=input.nextLine().trim();
            if(text.isEmpty()){
                System.out.println("This cannot be empty.Please try again.");
            }

        }
        return text;
    }
    static void storeJob(String title,String description,String date,String status){
        titles[jobCount]=title;
        descriptions[jobCount]=description;
        dates[jobCount]=date;
        statuses[jobCount]=status;
        jobCount++;
    }


    static void addJob() {
        if(jobCount>=titles.length){
            System.out.println("Sorry,the job list is full!");
            return;
        }
        System.out.println("\n==== ADD NEW JOB ====");
        String title=askForText("Enter job title: ");
        String description = askForText("Enter job description: ");
        String date = askForText("Enter job date(e.g 25-11-2026): ");
        storeJob(title,description,date,"Pending");

        System.out.println("\nJob added successfully!");
        System.out.println("Title: " + title);
        System.out.println("Status: Pending");

    }
    static void viewJobs() {

            if (jobCount == 0) {
                System.out.println("No jobs available!");
                return;
            }
            else{
                System.out.println("\n==== VIEW ALL JOBS ====");
            }
            for (int i = 0; i < jobCount; i++) {

                System.out.println("\nJob " + (i + 1));
                System.out.println("-------------------------");
                System.out.println("Title       : " + titles[i]);
                System.out.println("Description : " + descriptions[i]);
                System.out.println("Date        : " + dates[i]);
                System.out.println("Status      : " + statuses[i]);

          }
       }

    static void searchJob() {
    System.out.println("\n==== SEARCH JOB ====");

    if (jobCount == 0) {
        System.out.println("No jobs available to search!");
        return;
    }
    System.out.print("Enter Job Title or Keyword: ");
    String keyword = input.nextLine().trim();

    if (keyword.isEmpty()) {
        System.out.println("Search keyword cannot be empty!");
        return;
    }
    boolean found = false;

    for (int i = 0; i < jobCount; i++) {

        if (titles[i].toLowerCase().contains(keyword.toLowerCase()) ||
            descriptions[i].toLowerCase().contains(keyword.toLowerCase())) {

            System.out.println("\nJob Found!");
            System.out.println("-------------------------");
            System.out.println("Title       : " + titles[i]);
            System.out.println("Description : " + descriptions[i]);
            System.out.println("Date        : " + dates[i]);
            System.out.println("Status      : " + statuses[i]);

            found = true;
        }
    }

    if (found == false) {
        System.out.println("Job not found!");
    }

}

    static void updateJob() {

            if (jobCount <= 0) {

                System.out.println("No jobs available.");
                return;
            }

            System.out.println("\nAvailable Jobs:");

            for (int i = 0; i < jobCount; i++) {
                System.out.println((i + 1) + ". " + titles[i] + " (" + statuses[i] + ")");
            }


            System.out.print("Enter job number: ");

            int index = input.nextInt() - 1;
            input.nextLine();

            if (index < 0 || index >= jobCount) {
                System.out.println("Invalid job number.");
                return;
            }

            System.out.println("\nSelect Status:");
            System.out.println("1. Pending");
            System.out.println("2. In Progress");
            System.out.println("3. Completed");

            System.out.print("Choice: ");
            int choice = input.nextInt();
            input.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    statuses[index] = "Pending";
                    break;
                case 2:
                    statuses[index] = "In Progress";
                    break;
                case 3:
                    statuses[index] = "Completed";
                    break;
                default:
                   System.out.println("Invalid status.");
                   return;
            }

            System.out.println("Job status updated successfully!");

    }

    static void deleteJob() {

            if (jobCount == 0) {
                System.out.println("\nNo jobs available to delete.");
                return;
            }
            System.out.println("\n========== DELETE JOB ==========");
            System.out.println("Available Jobs:");

            for (int i = 0; i < jobCount; i++) {
                System.out.println((i + 1) + ". " + titles[i]);
            }

            System.out.print("\nEnter the job title you want to delete: ");
            String deleteTitle = input.nextLine().trim();

            int index = -1;


            for (int i = 0; i < jobCount; i++) {

                if (titles[i] != null &&
                        titles[i].equalsIgnoreCase(deleteTitle)) {

                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("\nJob not found!");
                return;
            }

            for (int i = index; i < jobCount - 1; i++) {

                titles[i] = titles[i + 1];
                descriptions[i] = descriptions[i + 1];
                dates[i] = dates[i + 1];
                statuses[i] = statuses[i + 1];

            }

            jobCount--;

            titles[jobCount] = null;
            descriptions[jobCount] = null;
            dates[jobCount] = null;
            statuses[jobCount] = null;

            System.out.println("\nJob deleted successfully!");
            System.out.println("Deleted Job: " + deleteTitle);
    }

    static void jobSummary() {

            if (jobCount == 0) {
                System.out.println("\nNo jobs available to delete.");
                return;
            }

            System.out.println("\n========== DELETE JOB ==========");
            System.out.println("Available Jobs:");

            for (int i = 0; i < jobCount; i++) {
                System.out.println((i + 1) + ". " + titles[i]);
            }

            System.out.print("\nEnter the job title you want to delete: ");
            String deleteTitle = input.nextLine().trim();

            int index = -1;

            for (int i = 0; i < jobCount; i++) {

                if (titles[i] != null &&
                        titles[i].equalsIgnoreCase(deleteTitle)) {

                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("\nJob not found!");
                return;
            }

            for (int i = index; i < jobCount - 1; i++) {

                titles[i] = titles[i + 1];
                descriptions[i] = descriptions[i + 1];
                dates[i] = dates[i + 1];
                statuses[i] = statuses[i + 1];

            }

            jobCount--;

            titles[jobCount] = null;
            descriptions[jobCount] = null;
            dates[jobCount] = null;
            statuses[jobCount] = null;

            System.out.println("\nJob deleted successfully!");
            System.out.println("Deleted Job: " + deleteTitle);
        }

}