import java.util.*;

public class TowerOfHanoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().trim();  // example: 2:4

        String[] parts = input.split(":");
        if (parts.length != 2) {
            System.out.println("Invalid input");
            return;
        }

        int start = Integer.parseInt(parts[0]);
        int n = Integer.parseInt(parts[1]);

        long moves = (long) Math.pow(2, n) - 1;
        System.out.println(start + " : " + moves);

        sc.close();
    }
}
