import java.util.*;

public class EvenSumPairs {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        findEvenSumPairs(arr);
    }

    static void findEvenSumPairs(int[] arr) {
        Set<Integer> unique = new HashSet<>();
        for (int num : arr) unique.add(num); // remove duplicates

        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();

        for (int num : unique) {
            if (num % 2 == 0) evens.add(num);
            else odds.add(num);
        }

        int evenPairs = evens.size() * (evens.size() - 1) / 2;
        int oddPairs = odds.size() * (odds.size() - 1) / 2;
        int totalPairs = evenPairs + oddPairs;

        System.out.println("Total unique pairs: " + totalPairs);
        System.out.println("Even-Even pairs: " + evenPairs);
        System.out.println("Odd-Odd pairs: " + oddPairs);

        if (totalPairs == 0) {
            System.out.println("No pairs found");
            return;
        }

        if (!evens.isEmpty()) {
            System.out.println("\nEven-Even pairs:");
            printPairs(evens);
        }
        if (!odds.isEmpty()) {
            System.out.println("\nOdd-Odd pairs:");
            printPairs(odds);
        }
    }

    static void printPairs(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                System.out.println(list.get(i) + " " + list.get(j));
            }
        }
    }
}

//  static void findEvenSumPairs(int[] arr) {
//         Set<Integer> unique = new LinkedHashSet<>();
//         for (int num : arr) unique.add(num); // remove duplicates

//         List<Integer> nums = new ArrayList<>(unique);
//         int count = 0;

//         System.out.println("Pairs whose sum is divisible by 2:");
//         for (int i = 0; i < nums.size(); i++) {
//             for (int j = i + 1; j < nums.size(); j++) {
//                 int a = nums.get(i), b = nums.get(j);
//                 if ((a + b) % 2 == 0) {
//                     System.out.println(a + " " + b);
//                     count++;
//                 }
//             }
//         }

//         if (count == 0)
//             System.out.println("No pairs found");
//         System.out.println("Total unique pairs: " + count);
//     }