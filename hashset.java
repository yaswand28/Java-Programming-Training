import java.util.HashSet;
public class hashset {
    public static void main(String[] args) {
        HashSet<String> courses = new HashSet<>();
        courses.add("Java");
        courses.add("Python");
        courses.add("Data Structures");
        courses.add("C"); 
        System.out.println("Courses :" + courses);
        System.out.println("Is Python available? " + courses.contains("Python"));
        courses.remove("Data Structures");
        System.out.println("Courses: " + courses);
        System.out.println("Total courses: " + courses.size());
    }
}
