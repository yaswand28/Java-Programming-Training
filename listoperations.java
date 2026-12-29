import java.util.*;
public class listoperations {
    public static void main(String[] args) {
        ArrayList<String> shoppinglist = new ArrayList<>();
        shoppinglist.add("Milk");
        shoppinglist.add("Bread");
        shoppinglist.add("Eggs");
        shoppinglist.add("Maggi");
        shoppinglist.add("Vermicelli");
        shoppinglist.add("Maida");
        System.out.println("The shopping list elements are: " + shoppinglist);
        shoppinglist.set(1,"Biscuits");
        System.out.println(shoppinglist.contains("Vermicelli"));
        shoppinglist.remove(3);
        System.out.println("The final elements are: " + shoppinglist);
    }
}
