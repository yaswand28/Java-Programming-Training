import java.util.*;
public class iterator {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Akil");
        students.add("bob");
        students.add("charlie");
        students.add("Priya");
        Iterator<String> itr = students.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("Akil")){
                itr.remove();
            }
        }
        System.out.println("Updated Students List");
        System.out.println(students);
    }
}
