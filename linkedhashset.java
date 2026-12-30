import java.util.LinkedHashSet;
public class linkedhashset {
    public static void main(String[] args) {
        LinkedHashSet<String> courses = new LinkedHashSet<>();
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
