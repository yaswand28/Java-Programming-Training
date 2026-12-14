import java.util.Scanner;
public class matrixsubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows:");
        int rows = sc.nextInt();
        System.out.println("Enter cols:");
        int cols = sc.nextInt();
        int[][] A = new int[rows][cols];
        int[][] B = new int[rows][cols];
        int[][] C = new int[rows][cols];
        System.out.println("Enter First matrix:");
        for (int i = 0;i < rows;i++){
            for(int j = 0;j < cols; j++){
                A[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter second matrix:");
        for(int i = 0;i < rows;i++){
            for(int j = 0;j < cols;j++){
                B[i][j] = sc.nextInt();
            }
        }
        for (int i = 0;i < rows; i++){
            for (int j = 0;j < cols;j++){
                C[i][j] = A[i][j] - B[i][j];
            }
        }
        System.out.println("Subtraction Result:" );
        for (int i = 0;i < rows;i++){
            for(int j = 0; j < cols;j++){
                System.out.println(C[i][j] + "");
            }
            System.out.println();
        }
        sc.close();
    }    
}
