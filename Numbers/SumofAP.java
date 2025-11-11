
  import java.util.Scanner;

public class SumofAP {
    public static double sumOfAP(int a, int d, int n) {
        return (n / 2.0) * (2 * a + (n - 1) * d);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int d = sc.nextInt();
        int n = sc.nextInt();
        System.out.println(sumOfAP(a, d, n));
        sc.close();
    }
}


