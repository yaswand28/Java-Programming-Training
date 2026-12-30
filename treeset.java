import java.util.*;
public class treeset{
    public static void main(String[] args) {
        TreeSet<Integer> prices=new TreeSet<>();
        prices.add(2000);
        prices.add(5000);
        prices.add(6000);
        prices.add(8000);
        prices.add(1000);
        System.out.print("Accending order: ");
        System.out.println(prices);
        prices.descendingSet();
        System.out.print("Descending Order: ");
        System.out.println(prices);
        System.out.print("Highest price: ");
        System.out.println(prices.last());
        System.out.print("Lowest price: ");
        System.out.println(prices.first());
    }
}

