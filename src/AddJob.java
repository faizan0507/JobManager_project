import java.util.Scanner;
public class AddJob {

    static Scanner input = new Scanner(System.in);
    static final int MAX = 100;
    static String[] titles = new String[MAX];
    static String[] descriptions = new String[MAX];
    static String[] dates = new String[MAX];
    static String[] statuses = new String[MAX];
    static int jobCount = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

            if (jobCount >= MAX) {
                System.out.println("Sorry,the job list is full!");
                return;
            }
            System.out.println("\n==== ADD NEW JOB ====");
            String title = askForText("Enter job title: ");
            String description = askForText("Enter job description: ");
            String date = askForText("Enter job date(e.g 25-11-2026): ");
            storeJob(title, description, date, "Pending");

            System.out.println("\nJob added successfully!");
            System.out.println("Title: " + title);
            System.out.println("Status: ");

    }

    static void storeJob(String title,String description,String date,String status){
        titles[jobCount]=title;
        descriptions[jobCount]=description;
        dates[jobCount]=date;
        statuses[jobCount]=status;
        jobCount++;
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
}
