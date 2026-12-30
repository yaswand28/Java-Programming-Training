import java.util.*;
public class listiterator {
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("Maths");
        subjects.add("English");
        subjects.add("Tamil");
        subjects.add("Science");
        subjects.add("Computer Science");
        ListIterator<String> itr = subjects.listIterator();
        System.out.println("Forward Direction:");
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        System.out.println("Backward Direction");
        while(itr.hasPrevious()){
        System.out.println(itr.previous());
        }
    }
}
