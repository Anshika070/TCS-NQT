import java.util.*;

public class MakeEqualNumbers {

    static int minEle, maxEle;
    static Map<String, Integer> memo = new HashMap<>();

    public static int solve(int x, int y, int z) {
        if (x < minEle || y < minEle || z < minEle) return (int)1e9;
        if (x > maxEle || y > maxEle || z > maxEle) return (int)1e9;

        if (x == y && y == z) return 0;

        String key = x + "," + y + "," + z;
        if (memo.containsKey(key)) return memo.get(key);

        int op1 = solve(x + 1, y + 1, z - 1);
        int op2 = solve(x + 1, y - 1, z + 1);
        int op3 = solve(x - 1, y + 1, z + 1);

        int ans = 1 + Math.min(op1, Math.min(op2, op3));
        memo.put(key, ans);
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        minEle = Math.min(x, Math.min(y, z)) - 5;
        maxEle = Math.max(x, Math.max(y, z)) + 5;

        int result = solve(x, y, z);
        if (result > 1e8)
            System.out.println(-1);
        else
            System.out.println(result);
    }
}
