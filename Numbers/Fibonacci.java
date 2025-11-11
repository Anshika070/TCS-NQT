import java.util.*;

public class Fibonacci {
    public static void fibonacci(int n) {
        int n1 = 0, n2 = 1;

        if (n <= 0) return; 
        else if (n == 1) {
            System.out.print(n1);
            return;
        }

        System.out.print(n1 + " " + n2 + " ");

        for (int i = 2; i < n; i++) {
            int n3 = n1 + n2;
            System.out.print(n3 + " ");
            n1 = n2;
            n2 = n3;
        }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        fibonacci(n);
    }
}

