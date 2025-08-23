package KeepTheChange;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Arrays;
import java.util.Comparator;

public class KeepTheChange {
    public static List<Integer> computeChange(int amount, Set<Integer> coins) {
        List<Integer> res = new ArrayList<>();
        if (amount < 0 || coins == null || coins.isEmpty()) return res;

        int[] dp = new int[amount + 1];
        int[] prevCoin = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int c : coins) {
                if (i - c >= 0 && dp[i-c] != Integer.MAX_VALUE) {
                    if (dp[i] > dp[i - c] + 1) {
                        dp[i] = dp[i - c] + 1;
                        prevCoin[i] = c;
                    }
                }
            }
        }
        if (dp[amount] == Integer.MAX_VALUE) return res;
        int curr = amount;
        while (curr > 0) {
            int coin = prevCoin[curr];
            res.add(coin);
            curr -= coin;
        }
        res.sort(Comparator.reverseOrder());
        return res;
    }
}
