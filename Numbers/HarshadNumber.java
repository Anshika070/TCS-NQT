import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (isHarshad(n))
            System.out.println("Harshad Number");
        else
            System.out.println("Not a Harshad Number");
        sc.close();
    }

    static boolean isHarshad(int n) {
        int sum = 0, temp = n;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }
        return (n % sum == 0);
    }
}
