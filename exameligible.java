import java.util.Scanner;

public class exameligible {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter attendance and average marks
        System.out.print("Enter student attendance (%): ");
        double attendance = scanner.nextDouble();
        
        System.out.print("Enter student average marks: ");
        double averageMarks = scanner.nextDouble();
        
        // Check eligibility: attendance >= 75% AND average marks >= 40
        if (attendance >= 75 && averageMarks >= 40) {
            System.out.println("\nStudent is eligible for final exams.");
        } else {
            System.out.println("\nNot eligible.");
        }
        
        scanner.close();
    }
}
