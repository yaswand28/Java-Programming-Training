
import java.util.Scanner;
class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
class Student extends Person {
    int rollNumber;
    int mark1, mark2, mark3;
    Student(String name, int age, int rollNumber,
            int mark1, int mark2, int mark3) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }
    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }
    double calculateAverage() {
        return calculateTotal() / 3.0;
    }
    String calculateGrade() {
        double average = calculateAverage();
        if (average >= 90) {
            return "A";
        } else if (average >= 75) {
            return "B";
        } else if (average >= 50) {
            return "C";
        } else {
            return "Fail";
        }
    }
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Grade: " + calculateGrade());
    }
}
public class PersonStudentRelationship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int age = sc.nextInt();
        int rollNumber = sc.nextInt();
        int mark1 = sc.nextInt();
        int mark2 = sc.nextInt();
        int mark3 = sc.nextInt();
        Student student = new Student(
            name, age, rollNumber, mark1, mark2, mark3
        );
        student.displayDetails();
        sc.close();
    }
}
