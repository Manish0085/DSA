package Basic;

import java.util.Scanner;

public class RowColSum {

    public static void main(String[] args) {
        RowColSum obj = new RowColSum();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the row and col size: ");
        int row = sc.nextInt();
        int col = sc.nextInt();
        int[][] mat = new int[row][col];
        System.out.print("Enter the elements in the matrix: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        obj.rowSum(mat, row, col);
        obj.colSum(mat, row, col);

    }

    public void rowSum(int[][] mat, int row, int col) {
        for (int i = 0; i < row; i++) {
            int sum = 0;
            for (int j = 0; j < col; j++) {
                sum += mat[i][j];
            }
            System.out.println(i + "th row element's sum: " + sum);
        }
    }
    public void colSum(int[][] mat, int row, int col) {
        for (int i = 0; i < col; i++) {
            int sum = 0;
            for (int j = 0; j < row; j++) {
                sum += mat[j][i];
            }
            System.out.println(i + "th col element's sum: " + sum);
        }
    }
}
