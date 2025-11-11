import java.util.Scanner;

public class PrimeFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        findPrimeFactors(n);
        sc.close();
    }

    static void findPrimeFactors(int n) {
        
        while (n % 2 == 0) {
            System.out.print(2 + " ");
            n /= 2;
        }

        
        for (int i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                System.out.print(i + " ");
                n /= i;
            }
        }

        // for unique factors only
        // for (int i = 3; i * i <= n; i += 2) {
        // if (n % i == 0) {
        //     System.out.print(i + " ");
        //     while (n % i == 0)
        //         n /= i;

        
        if (n > 2)
            System.out.print(n);
    }
}
