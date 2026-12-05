import java.util.Scanner;

public class ClassAttendance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int boys = 0;
        int girls = 0;
        String input = "";

        System.out.println("Enter 'boy' or 'girl' to count students (type 'done' to finish):");

        // Keep looping as long as the user does not type "done"
        while (!input.equalsIgnoreCase("done")) {
            input = scanner.nextLine();

            if (input.equalsIgnoreCase("boy")) {
                boys++;
            } else if (input.equalsIgnoreCase("girl")) {
                girls++;
            } else if (!input.equalsIgnoreCase("done")) {
                System.out.println("Invalid entry. Please type 'boy', 'girl', or 'done'.");
            }
        }

        System.out.println("Total Boys: " + boys);
        System.out.println("Total Girls: " + girls);

        scanner.close();
    }
}
