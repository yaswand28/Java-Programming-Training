import java.util.*;
public class listoperations1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> salary = new ArrayList<>();
        System.out.println("Enter Salary 1: ");
        int a = sc.nextInt();
        System.out.println("Enter Salary 2: ");
        int b = sc.nextInt();
        System.out.println("Enter Salary 3: ");
        int c = sc.nextInt();
        System.out.println("Enter Salary 4: ");
        int d = sc.nextInt();
        System.out.println("Enter Salary 5: ");
        int e = sc.nextInt();
        salary.add(a);
        salary.add(b);
        salary.add(c);
        salary.add(d);
        salary.add(e);
        System.out.println("Total salary count: " + salary.size());
        salary.contains(25000);
        System.out.println(salary.contains(25000));
        salary.set(1,40000);
        System.out.println(salary);
        sc.close();
    }
}
