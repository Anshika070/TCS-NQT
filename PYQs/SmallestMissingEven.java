import java.util.*;

public class SmallestMissingEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Smallest missing even number: " + findMissingEven(arr));
        sc.close();
    }

    static int findMissingEven(int[] arr) {
        Set<Integer> evens = new HashSet<>();
        int maxEven = Integer.MIN_VALUE;

        // Collect even numbers and find the maximum even number
        for (int num : arr) {
            if (num % 2 == 0) {
                evens.add(num);
                maxEven = Math.max(maxEven, num);
            }
        }

        // If no even number exists in array
        if (evens.isEmpty())
            return 0; // smallest even number

        // Check for smallest missing even number
        for (int i = 0; i <= maxEven; i += 2) {
            if (!evens.contains(i))
                return i;
        }

        // If all even numbers up to max are present
        return maxEven + 2;
    }
}
