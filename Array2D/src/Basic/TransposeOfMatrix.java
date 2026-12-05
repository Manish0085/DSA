package Basic;

import java.util.Scanner;

public class TransposeOfMatrix {

    public static void main(String[] args) {
        TransposeOfMatrix obj = new TransposeOfMatrix();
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

        int[][] transpose = obj.transpose(mat, row, col);
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }


    }

    public int[][] transpose(int[][] mat, int row, int col) {
        int[][] transposeMat = new int[col][row];
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                transposeMat[i][j] = mat[j][i];
            }
        }
        return transposeMat;
    }
}
