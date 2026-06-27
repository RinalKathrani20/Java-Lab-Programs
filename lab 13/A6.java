import java.util.Scanner;

class RowSum extends Thread
{
    int[][] matrix;
    int row;

    RowSum(int[][] matrix, int row)
    {
        this.matrix = matrix;
        this.row = row;
    }

    public void run()
    {
        int sum = 0;

        for(int i = 0; i < matrix[row].length; i++)
        {
            sum = sum + matrix[row][i];
        }

        System.out.println("Sum of Row " + row + " = " + sum);
    }
}

public class A6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int m = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int n = sc.nextInt();

        int[][] matrix = new int[m][n];

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Create m threads
        RowSum[] t = new RowSum[m];

        for(int i = 0; i < m; i++)
        {
            t[i] = new RowSum(matrix, i);
            t[i].start();
        }

        // Wait for all threads to finish
        try
        {
            for(int i = 0; i < m; i++)
            {
                t[i].join();
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        sc.close();
    }
}