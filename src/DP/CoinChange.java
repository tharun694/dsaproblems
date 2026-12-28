package DP;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//



public class CoinChange {
    public CoinChange() {
        super();
    }

    static void main() {
        int[] arr = new int[]{1, 2, 5};
        System.out.println(coinChange(arr, 3));
    }

    public static int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        } else {
            int ans = helper(coins, amount, 0, 0, new int[coins.length]);
            return ans <= 0 ? -1 : ans;
        }
    }

    static int helper(int[] coins, int amount, int index, int sum, int[] dp) {
        if (index == coins.length) {
            return Integer.MAX_VALUE;
        } else if (sum == amount) {
            return 0;
        } else if (sum > amount) {
            return Integer.MAX_VALUE;
        } else {
            int take = helper(coins, amount, index, sum + coins[index], dp);
            if (take != Integer.MAX_VALUE) {
                ++take;
            }

            int untake = helper(coins, amount, index + 1, sum, dp);
            return dp[index] = Math.min(take, untake);
        }
    }
}
