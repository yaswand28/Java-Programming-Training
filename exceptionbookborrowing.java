import java.util.Scanner;
class BooksNotAvailableException extends Exception {
    BooksNotAvailableException(String message) {
        super(message);
    }
}
public class exceptionbookborrowing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int availableBooks = 30;
        try {
            System.out.print("Enter number of books required: ");
            int requiredBooks = sc.nextInt();
            if (requiredBooks <= 0) {
                throw new IllegalArgumentException(
                    "Book quantity must be positive!"
                );
            }
            if (requiredBooks > availableBooks) {
                throw new BooksNotAvailableException(
                    "Books are not available!"
                );
            }
            availableBooks = availableBooks - requiredBooks;
            System.out.println("Books borrowed successfully!");
            System.out.println("Remaining Books: " + availableBooks);
        } catch (BooksNotAvailableException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input!");
        }
        sc.close();
    }
}
