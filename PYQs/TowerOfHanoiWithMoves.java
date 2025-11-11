import java.util.*;

public class TowerOfHanoiWithMoves {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().trim();  // e.g. "2:4"

        String[] parts = input.split(":");
        if (parts.length != 2) {
            System.out.println("Invalid input");
            return;
        }

        int start = Integer.parseInt(parts[0]);
        int n = Integer.parseInt(parts[1]);

        long moves = (long) Math.pow(2, n) - 1;
        System.out.println(start + " : " + moves);
        System.out.println("\nSequence of moves:");

        towerOfHanoi(n, 'A', 'C', 'B'); // A=source, C=destination, B=auxiliary
        sc.close();
    }

    // Recursive function to show all moves
    static void towerOfHanoi(int n, char from, char to, char aux) {
        if (n == 0)
            return;

        towerOfHanoi(n - 1, from, aux, to);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        towerOfHanoi(n - 1, aux, to, from);
    }
}

