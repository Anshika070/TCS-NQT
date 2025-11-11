import java.util.*;

public class NonRepeatingElement {

    public static int findSingle(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : arr)
            map.put(num, map.getOrDefault(num, 0) + 1);

        for (int num : arr)
            if (map.get(num) == 1)
                return num;

        return -1;  
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.println(findSingle(arr));
    }
}

// Method 2
//  public static int findSingle(int[] arr) {
//         int xor = 0;
//         for (int num : arr)
//             xor ^= num;
//         return xor;
//     }
