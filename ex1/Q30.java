public class Q30 {
    public static void main(String[] args) {
        // A is 2x3, B is 3x2 → result C is 2x2
        int[][] A = {{1,2,3},{4,5,6}};
        int[][] B = {{7,8},{9,10},{11,12}};
        int[][] C = new int[2][2];
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                for (int k = 0; k < 3; k++)
                    C[i][j] += A[i][k] * B[k][j];
        System.out.println("Matrix Multiplication Result (2x2):");
        for (int[] row : C) {
            for (int val : row) System.out.print(val + "\t");
            System.out.println();
        }
    }
}
