import java.util.Scanner;

public class Power {
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double base = sc.nextDouble();
        int exponent = sc.nextInt();
        System.out.println(power(base, exponent));
        sc.close();
    }

    static double power(double base, int exponent) {
        if (exponent == 0)
            return 1;
        if (exponent < 0)
            return 1 / power(base, -exponent);

        double half = power(base, exponent / 2);
        if (exponent % 2 == 0)
            return half * half;
        else
            return base * half * half;
    }
//     static double power(double base, int exponent) {
//     if (exponent == 0)
//         return 1;
//     else if (exponent > 0)
//         return base * power(base, exponent - 1);
//     else
//         return 1 / power(base, -exponent);
// }

}
