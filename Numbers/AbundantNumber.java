import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (isAbundant(n))
            System.out.println("Abundant Number");
        else
            System.out.println("Not an Abundant Number");
        sc.close();
    }

    static boolean isAbundant(int n) {
        int sum = 1; 
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                if (i == n / i)
                    sum += i; 
                else
                    sum += i + (n / i); 
            }
        }
        return sum > n && n > 1;
    }
}

