public class MaxProfitDelivery {
    public static void main(String[] args) { int[] weights = {20, 30, 15, 10};
    int[] profits = {100, 120, 60, 45}; int capacity = 50;
    int maxProfit = knapsackMaxProfit(weights, profits, capacity); System.out.println("Maximum profit: ₹" + maxProfit);
    }
    public static int knapsackMaxProfit(int[] weights, int[] profits, int capacity) { int n = weights.length;
    int[][] dp = new int[n + 1][capacity + 1]; for (int i = 1; i <= n; i++) {
    for (int w = 1; w <= capacity; w++) { if (weights[i - 1] <= w) {
    dp[i][w] = Math.max(dp[i - 1][w], profits[i - 1] + dp[i - 1][w - weights[i - 1]]);
    } else {
    dp[i][w] = dp[i - 1][w];
    }
    }
    }
    return dp[n][capacity];
    }
    }
    