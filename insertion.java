import java.util.Scanner;
public class insertion {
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
        int value = sc.nextInt();
        int temp = arr[r-1][c-1];
        arr[r-1][c-1] = value;

        for(int j = c; j < cols; j++) {
            int t = arr[r-1][j];
            arr[r-1][j] = temp;
            temp = t;
        }
        for(int i = r; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                int t = arr[i][j];
                arr[i][j] = temp;
                temp = t;
            }
        }
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}