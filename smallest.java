
import java.util.Scanner;

public class smallest {
    public static void main(String args[])
    {
    Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] arr=new int[rows][cols];
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
                arr[i][j]=sc.nextInt();

        }
        for(int j=0;j<rows;j++)
        {int small=arr[0][j];
            for(int i=0;i<cols;i++)
            {if(arr[i][j]<small)
                small=arr[i][j];
            }System.out.print("small:"+small);
            System.out.println();
        }
}
}
