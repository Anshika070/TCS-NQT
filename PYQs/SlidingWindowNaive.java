import java.util.*;

public class SlidingWindowNaive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        System.out.print("Enter window size k: ");
        int k = sc.nextInt();

        printMaxInWindows(arr, k);
        sc.close();
    }

    static void printMaxInWindows(int[] arr, int k) {
        int n = arr.length;
        System.out.println("Maximums in each window:");
        for (int i = 0; i <= n - k; i++) {
            int max = arr[i];
            for (int j = i; j < i + k; j++) {
                if (arr[j] > max)
                    max = arr[j];
            }
            System.out.print(max + " ");
        }
    }
}

// static List<Integer> maxSlidingWindow(int[] arr, int k) {
//         Deque<Integer> dq = new LinkedList<>();
//         List<Integer> res = new ArrayList<>();
//         int n = arr.length;

//         for (int i = 0; i < n; i++) {

//             while (!dq.isEmpty() && dq.peekFirst() <= i - k)
//                 dq.pollFirst();

//             while (!dq.isEmpty() && arr[dq.peekLast()] < arr[i])
//                 dq.pollLast();

//             dq.offerLast(i);

//             if (i >= k - 1)
//                 res.add(arr[dq.peekFirst()]);
//         }

//         return res;
//     }
