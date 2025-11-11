import java.util.*;

public class RangeSum {

    static long rangeSum(int i, int j) {
        if (i < 0 || j > 9999 || i > j) {
            System.out.println("Invalid range");
            return -1;
        }
        return (long) j * (j + 1) / 2 - (long) (i - 1) * i / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        int j = sc.nextInt();
        long sum = rangeSum(i, j);
        if (sum != -1)
            System.out.println(sum);
    }
}

