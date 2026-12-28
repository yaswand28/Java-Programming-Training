import java.util.Scanner;
class InvalidOperationException extends Exception {
    public InvalidOperationException(String message) {
        super(message);
    }
}
public class customexceptionpractice1.java {
    // Method to validate marks and check pass/fail status
    public static void checkResult(int marks) throws InvalidOperationException {
        if (marks < 0 || marks > 100) {
            throw new InvalidOperationException("Invalid marks: " + marks + ". Marks must be between 0 and 100.");
        }
        
        // Assuming 40 is the passing mark
        if (marks >= 40) {
            System.out.println("Result: Passed!");
        } else {
            System.out.println("Result: Failed.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter student marks (0 - 100): ");
        int marks = scanner.nextInt();

        try {
            checkResult(marks);
        } catch (InvalidOperationException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
