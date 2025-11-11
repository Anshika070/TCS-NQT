import java.util.*;

public class MinInMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows (m): ");
        int m = sc.nextInt();

        System.out.print("Enter number of columns (n): ");
        int n = sc.nextInt();

        // Check for invalid input
        if (m <= 0 || n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int[][] matrix = new int[m][n];
        System.out.println("Enter " + (m * n) + " elements:");

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int minVal = matrix[0][0];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] < minVal)
                    minVal = matrix[i][j];
            }
        }

        System.out.println("Minimum value in matrix: " + minVal);
        sc.close();
    }
}
