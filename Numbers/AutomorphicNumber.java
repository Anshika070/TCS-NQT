import java.util.Scanner;

public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (isAutomorphic(n))
            System.out.println("Automorphic Number");
        else
            System.out.println("Not an Automorphic Number");
        sc.close();
    }

    static boolean isAutomorphic(int n) {
        int square = n * n;
        int temp = n;
        while (temp > 0) {
            if (temp % 10 != square % 10)
                return false;
            temp /= 10;
            square /= 10;
        }
        return true;
    }
}
