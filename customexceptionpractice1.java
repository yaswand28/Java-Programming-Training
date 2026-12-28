import java.util.Scanner;
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}
public class customexceptionpractice1 {
    public static void checkResult(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid marks: " + marks + ". Marks must be between 0 and 100.");
        }
        if (marks >= 40) {
            System.out.println("Result: Passed!");
        } else {
            System.out.println("Result: Failed.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student marks (0 - 100): ");
        int marks = sc.nextInt();

        try {
            checkResult(marks);
        } catch (InvalidMarksException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
