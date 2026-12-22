import java.util.Scanner;
import java.io.*;
public class JobManager {

    static final int MAX = 100;
    static final String FILE_NAME = "jobs.txt";
    static Scanner input = new Scanner(System.in);
    static String[] titles = new String[MAX];
    static String[] descriptions = new String[MAX];
    static String[] dates = new String[MAX];
    static String[] statuses = new String[MAX];
    static int jobCount = 0;

    // Don't do any change in class. Writ2.e code in your own assigned methods.
    // If  you want any change ask me (Faizan) for the changing in class

    public static void main (String[] args) {

        loadJobs();

        int choice;
        do {
            while(true) {
                showMenu();
                try {
                    System.out.print("\nEnter your choice: ");
                    choice = Integer.parseInt(input.nextLine().trim());
                    break;
                }
                catch (Exception e) {
                    System.out.println(e.getMessage());
                    System.out.println("Please enter valid number");
                }
            }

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
                    updateJobStatus();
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

    // Save Jobs To File

    static void saveJobs() {
        PrintWriter writer = null;

        try {
            writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (int i = 0; i < jobCount; i++) {
                writer.println(titles[i].replace(" | ", "-") + " | "
                        + descriptions[i].replace(" | ", "-") + " | "
                        + dates[i].replace(" | ", "-") + " | "
                        + statuses[i]);
            }
        }
        catch (IOException e) {
            System.out.println("\nError saving jobs!");
        }
        finally {
            if (writer != null) {
                writer.close();
            }
        }
    }

    static void loadJobs() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        Scanner reader = null;

        try {
            reader = new Scanner(file);

            while (reader.hasNextLine() && jobCount < MAX) {
                String[] parts = reader.nextLine().split("\\|");

                if (parts.length == 4) {
                    storeJob(parts[0], parts[1], parts[2], parts[3]);
                }
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("\nError loading jobs!");
        }
        finally {
            if (reader != null) {
                reader.close();
            }
        }
    }

    // Show Menu

    static void showMenu() {
        System.out.println("\n==== JOB MANAGER ====\n");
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

    // Add Job

    static void addJob() {

        if(jobCount >= titles.length){
            System.out.println("Sorry,the job list is full!");
            return;
        }
        System.out.println("\n==== ADD NEW JOB ====");
        String title = askForText("Enter job title: ");
        String description = askForText("Enter job description: ");
        String date = askForText("Enter date(e.g 25-11-2026): ");
        storeJob(title,description,date,"Pending");
        saveJobs();

        System.out.println("\nJob added successfully!");
        System.out.println("Title: " + title);
        System.out.println("Status: Pending");

    }

    // View Job

    static void viewJobs() {

        if (jobCount == 0) {
            System.out.println("No jobs available!");
            return;
        }

        System.out.println("\n==== VIEW ALL JOBS ====");

        for (int i = 0; i < jobCount; i++) {

            System.out.println("\nJob " + (i + 1));
            System.out.println("-------------------------");
            System.out.println("Title       : " + titles[i]);
            System.out.println("Description : " + descriptions[i]);
            System.out.println("Date        : " + dates[i]);
            System.out.println("Status      : " + statuses[i]);

        }
    }

    // Search Job

    static void searchJob() {

        if (jobCount == 0) {
            System.out.println("\nNo jobs available to search!");
            return;
        }

        System.out.println("\n==== SEARCH JOB ====");
        System.out.println("Available Jobs:");

        for (int i = 0; i < jobCount; i++) {
            System.out.println((i + 1) + ". " + titles[i]);
        }

        System.out.print("\nEnter the job number to search: ");

        int jobNumber;
        try {
            jobNumber = Integer.parseInt(input.nextLine().trim());
        }
        catch (NumberFormatException e) {
            System.out.println("\nInvalid input! Please enter a number.");
            return;
        }

        if (jobNumber < 1 || jobNumber > jobCount) {
            System.out.println("\nJob not found!");
            return;
        }

        int index = jobNumber - 1;

        System.out.println("\nJob Found!");
        System.out.println("-------------------------");
        System.out.println("Title       : " + titles[index]);
        System.out.println("Description : " + descriptions[index]);
        System.out.println("Date        : " + dates[index]);
        System.out.println("Status      : " + statuses[index]);

    }

    // Update Job Status

    static void updateJobStatus() {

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

        System.out.print("Enter choice: ");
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

        saveJobs();
        System.out.println("Job status updated successfully!");

    }

    // Delete Job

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

        System.out.print("\nEnter the job number you want to delete: ");

        int jobNumber;
        try {
            jobNumber = Integer.parseInt(input.nextLine().trim());
        }
        catch (NumberFormatException e) {
            System.out.println("\nInvalid input! Please enter a number.");
            return;
        }

        if (jobNumber < 1 || jobNumber > jobCount) {
            System.out.println("\nJob not found!");
            return;
        }

        int index = jobNumber - 1;
        String deletedTitle = titles[index];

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

        saveJobs();

        System.out.println("\nJob deleted successfully!");
        System.out.println("Deleted Job: " + deletedTitle);
    }

    // Job Summary

    static void jobSummary() {
        int completed = 0;
        int pending = 0;
        int inProgress = 0;

        // Count jobs according to their status
        for (int i = 0; i < jobCount; i++) {

            if (statuses[i] == null) {
                continue;
            }

            if (statuses[i].equalsIgnoreCase("Completed")) {

                completed++;

            } else if (statuses[i].equalsIgnoreCase("Pending")) {

                pending++;

            } else if (statuses[i].equalsIgnoreCase("In Progress")) {

                inProgress++;

            }

        }

        // Display summary report

        System.out.println("\n==== JOB SUMMARY ====");

        System.out.println("Total Jobs: " + jobCount);

        System.out.println("Completed Jobs: " + completed);

        System.out.println("Pending Jobs: " + pending);

        System.out.println("In Progress Jobs: " + inProgress);

        System.out.println("\n========================================");

    }

}