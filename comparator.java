import java.util.*;
class Student {
    int id;
    String name;
    int marks;
    Student(int id,String name,int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}
class NameComparator implements Comparator<Student>{
    public int compare(Student s1,Student s2){
        return s1.name.compareTo(s2.name);
    }
}
public class comparator{
    public static void main(String[] args){
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "abc", 85));
        Collections.sort(students);
        System.out.println("Students sorted by marks");
        for(Student s : students){
            System.out.println(s.id + " "+s.name+" "+s.marks);
        }
    }
}