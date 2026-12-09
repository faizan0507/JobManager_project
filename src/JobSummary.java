import java.util.Scanner;
public class JobSummary {

    static Scanner input = new Scanner(System.in);
    static final int MAX = 100;
    static String[] titles = new String[MAX];
    static String[] descriptions = new String[MAX];
    static String[] dueDates = new String[MAX];
    static String[] statuses = new String[MAX];
    static int count = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        jobSummary();
    }

    public static void jobSummary() {

        System.out.println("\n===== JOB SUMMARY =====");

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

        System.out.println("\nTotal Jobs: " + count);
        System.out.println("Pending Jobs: " + pending);
        System.out.println("In Progress Jobs: " + inProgress);       System.out.println("Completed Jobs: " + completed);
        System.out.println("\n=======================");

    }
}


//import java.util.Scanner;
//public class JobSummary {
//
//    static Scanner input = JobManager.input;
//
//    static final int MAX = JobManager.MAX;
//
//    static String[] titles = JobManager.titles;
//
//    static String[] descriptions = JobManager.descriptions;
//
//    static String[] dueDates = JobManager.dueDates;
//
//    static String[] statuses = JobManager.statuses;
//
//    static int count = 0;
//
//    public static void main(String[] args) {
//
//        jobSummary();
//
//    }
//
//    public static void jobSummary() {
//
//        System.out.println("\n===== JOB SUMMARY =====");
//
//        int pending = 0;
//        int inProgress = 0;
//        int completed = 0;
//
//        if (JobManager.count == 0) {
//            System.out.println("No jobs available.");
//
//            return;
//        }
//
//        for (int i = 0; i < JobManager.count; i++) {
//
//            String status = statuses[i];
//
//            if (status == null) {
//
//                continue;
//            }
//
//            if (status.equalsIgnoreCase("Pending")) {
//
//                pending++;
//
//            } else if (status.equalsIgnoreCase("In Progress")) {
//
//                inProgress++;
//
//            } else if (status.equalsIgnoreCase("Completed")) {
//
//                completed++;
//            }
//        }
//
//        System.out.println("\nTotal Jobs: " + JobManager.count);
//        System.out.println("Pending Jobs: " + pending);
//        System.out.println("In Progress Jobs: " + inProgress);       System.out.println("Completed Jobs: " + completed);
//        System.out.println("\n=======================");
//
//    }
//}