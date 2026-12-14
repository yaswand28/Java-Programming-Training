import java.util.Scanner;
public class threedarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner("System.in");
        System.out.println("Enter rows:");
        int row = sc.nextInt();
        System.out.println("Enter columns:");
        int column = sc.nextInt();
        System.out.println("Enter blocks:");
        int block = sc.nextInt();
        int[][][] arr = new int [row][column][block];
        System.out.println("Enter array elements:");
        for (int i = 0; i < row;i++){
            for (int j = 0;j < column;j++){
                for (int k = 0;k < block;k++){
                    arr[i][j][k] = sc.nextInt();
                }
                System.out.println();
            }System.out.println("Next Block");
        }
        sc.close();
    }
    
}
