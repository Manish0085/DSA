package Basic;

import java.util.Scanner;

public class DiagonalSum {
    public static void main(String[] args) {
        DiagonalSum obj = new DiagonalSum();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of square matrix: ");
        int n = sc.nextInt();

        int[][] mat = new int[n][n];
        System.out.print("Enter the elements in the matrix: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.println("Sum of primary diagonal:  "+ obj.primaryDiagonalSum(mat, n));
        System.out.println("Sum of primary diagonal:  " + obj.secondaryDiagonalSum(mat, n));

    }

    public int primaryDiagonalSum(int[][] mat, int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += mat[i][i];
        }
        return sum;
    }
    public int secondaryDiagonalSum(int[][] mat, int n) {
        int sum = 0;
        for (int i = 0, j = n-1; i < n && j >= 0; i++, j--) {
            sum += mat[i][j];
        }
        return sum;
    }

}
