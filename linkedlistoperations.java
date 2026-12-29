import java.util.*;
public class linkedlistoperations {
    public static void main(String[] args) {
        LinkedList<String> movienames = new LinkedList<>();
        movienames.add("Irandu Vaanam");
        movienames.add("96");
        movienames.add("Mein Vaapus Aavunga");
        movienames.add("Dorothy");
        movienames.add("Joe");
        System.out.println("The movies are: " + movienames);
        movienames.addFirst("Love Bite");
        movienames.addLast("Jananayagan");
        System.out.println(movienames.peek());
        System.out.println(movienames.poll());
        movienames.remove("Dorothy");
        System.out.println(movienames.contains("Jananayagan"));
        System.out.println(movienames.size());
        System.out.println(movienames);
    }
}
