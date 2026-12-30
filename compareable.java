import java.util.*;
class Student implements Comparable<Student>{
    int id;
    String name;
    int marks;

    Student(int id,String name,int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public int compareTo(Student s){
        return this.marks - s.marks;
    }
}
public class compareable{
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "Abc", 85));
        students.add(new Student(102, "xyz", 90));
        students.add(new Student(103, "xxy", 60));
        students.add(new Student(104, "aaa", 54));
        Collections.sort(students);
        System.out.println("Students sorted by marks");
        for(Student s : students){
            System.out.println(s.id + " "+s.name+" "+s.marks);
        }
    }
}
