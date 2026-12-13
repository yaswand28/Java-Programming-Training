
import java.util.Scanner;
import java.util.Arrays;
class arrayyoperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = {10, 20, 30, 40};
        int pos, val, i;

        System.out.println("1.Insert 2.Update 3.Delete 4.Search");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                pos = sc.nextInt();
                val = sc.nextInt();
                for (i = a.length - 1; i >= pos; i--)
                    a[i] = a[i - 1];
                a[pos - 1] = val;
                break;

            case 2:
                pos = sc.nextInt();
                val = sc.nextInt();
                a[pos - 1] = val;
                break;

            case 3:
                pos = sc.nextInt();
                for (i = pos - 1; i < a.length - 1; i++)
                    a[i] = a[i + 1];
                break;

            case 4:
                val = sc.nextInt();
                for (i = 0; i < a.length; i++)
                    if (a[i] == val)
                        System.out.println("Found at " + (i + 1));
        }

        System.out.println(Arrays.toString(a));
        sc.close();
    }
}
