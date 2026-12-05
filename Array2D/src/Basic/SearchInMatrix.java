package Basic;

public class SearchInMatrix {

    public int[] search(int[][] mat, int key) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == key)
                    return new int[]{i, j};
            }

        }
        return new int[]{-1, -1};
    }
}
