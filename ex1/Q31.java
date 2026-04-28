public class Q31 {
    public static void main(String[] args) {
        int[][] M = {{1,2,3},{4,5,6},{7,8,9}};
        int rows = M.length, cols = M[0].length;
        int[][] T = new int[cols][rows];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                T[j][i] = M[i][j];
        System.out.println("Transpose:");
        for (int[] row : T) {
            for (int val : row) System.out.print(val + "\t");
            System.out.println();
        }
    }
}
