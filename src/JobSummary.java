import java.util.Scanner;

public class JobSummary {

    static Scanner input = JobManager.input;
    static final int MAX = 100;
    static String[] titles = JobManager.titles;
    static String[] descriptions = JobManager.descriptions;
    static String[] dueDates = JobManager.dates;
    static String[] statuses = JobManager.statuses;
    static int count = 0;

    public static void main(String[] args) {
        jobSummary();
    }

    public static void jobSummary() {
        count = JobManager.jobCount;

        int pending = 0;
        int inProgress = 0;
        int completed = 0;

        if (count == 0) {
            System.out.println("No jobs available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            String status = statuses[i];

            if (status == null) {
                continue;
            }

            if (status.equalsIgnoreCase("Pending")) {
                pending++;
            } else if (status.equalsIgnoreCase("In Progress")) {
                inProgress++;
            } else if (status.equalsIgnoreCase("Completed")) {
                completed++;
            }
        }

        System.out.println("\n===== JOB SUMMARY =====");
        System.out.println("\nTotal Jobs: " + count);
        System.out.println("Pending Jobs: " + pending);
        System.out.println("In Progress Jobs: " + inProgress);
        System.out.println("Completed Jobs: " + completed);
        System.out.println("\n=======================");
    }
}