import java.util.Scanner;
public class maxtwodarray{
    public static void main (String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter rows:");{
            int rows = sc.nextInt();
            System.out.println("Enter cols:");
            int cols = sc.nextInt();
            int[][] arr = new int[rows][cols];
            System.out.println("Enter matrix elements:");
            for (int i = 0;i < rows;i++){
                for (int j = 0;j < cols;j++){
                    arr[i][j] = sc.nextInt();
                }
            }
            int max = arr[0][0];
            for (int i = 0;i < rows;i++){
                for (int j = 0;j < cols;j++){
                    if (max < arr[i][j]){
                        max = arr[i][j];
                    }
                }
            }
            System.out.print("The greatest element is " + max);
        }
        sc.close();
    }
}
