import java.util.*;

public class SubarrayWithTargetSum {

    public static void findSubarray(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int currSum = 0;

        for (int i = 0; i < arr.length; i++) {
            currSum += arr[i];
            if (currSum == target) {
                System.out.println("Subarray found from index 0 to " + i);
                return;
            }
            if (map.containsKey(currSum - target)) {
                System.out.println("Subarray found from index " + (map.get(currSum - target) + 1) + " to " + i);
                return;
            }
            map.put(currSum, i);
        }
        System.out.println("No subarray found with the given sum.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int target = sc.nextInt();
        findSubarray(arr, target);
    }
}
