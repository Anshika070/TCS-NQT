import java.util.*;
public class SumofGP {

    // Function to calculate sum of GP
    public static double sumOfGP(double a, double r, int n) {
        if (r == 1) {
            return a * n;
        } else {
            return a * (Math.pow(r, n) - 1) / (r - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first term (a): ");
        double a = sc.nextDouble();

        System.out.print("Enter common ratio (r): ");
        double r = sc.nextDouble();

        System.out.print("Enter number of terms (n): ");
        int n = sc.nextInt();

        double sum = sumOfGP(a, r, n);
        System.out.println("Sum of the GP: " + sum);
    }
}


