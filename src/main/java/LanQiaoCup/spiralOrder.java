package LanQiaoCup;

public class spiralOrder {
    public int[][] generateMatrix(int n) {
        int range = n / 2;
        int startX = 0;
        int startY = 0;
        int offset = 1;
        int number = 1;
        int[][] matrix = new int[n][n];
        while (range > 0) {
            for (int i = startX; i < n - offset; i++) {
                matrix[startY][i] = number++;
            }
            for (int i = startY; i < n - offset; i++) {
                matrix[i][n - offset] = number++;
            }
            for (int i = n - offset; i > startX; i--) {
                matrix[n - offset][i] = number++;
            }
            for (int i = n - offset; i > startY; i--) {
                matrix[i][startX] = number++;
            }
            range--;
            offset++;
            startX++;
            startY++;
        }
        if (n % 2 == 1) {
            matrix[n / 2][n / 2] = n * n;
        }
        return matrix;
    }
}
