import java.util.Scanner;
public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int rows = 3, cols = 3;
        int[][] arr = new int[rows][cols];
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int r = sc.nextInt();
        int c = sc.nextInt();
        for(int j = c-1; j < cols-1; j++) {
            arr[r-1][j] = arr[r-1][j+1];
        }
        for(int i = r-1; i < rows-1; i++) {
            arr[i][cols-1] = arr[i+1][0];
            for(int j = 0; j < cols-1; j++) {
                arr[i][j] = arr[i][j+1];
            }
        }
        arr[rows-1][cols-1] = 0;
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}