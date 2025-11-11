import java.util.*;

public class ZigZagMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows (m): ");
        int m = sc.nextInt();
        System.out.print("Enter number of columns (n): ");
        int n = sc.nextInt();

        if (m <= 0 || n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int[][] matrix = new int[m][n];
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nZig-Zag Row-wise Pattern:");
        printZigZag(matrix, m, n);
        sc.close();
    }

    static void printZigZag(int[][] matrix, int m, int n) {
        for (int i = 0; i < m; i++) {
            if (i % 2 == 0) {
                // Even row → Left to Right
                for (int j = 0; j < n; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
            } else {
                // Odd row → Right to Left
                for (int j = n - 1; j >= 0; j--) {
                    System.out.print(matrix[i][j] + " ");
                }
            }
            System.out.println(); // move to next line after each row
        }
    }
}
