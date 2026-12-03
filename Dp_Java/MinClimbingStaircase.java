public class MinClimbingStaircase {

    //Minimum  Cost

    public static void main(String[] args) {

        int cost[] = {10, 15, 20, 5};
        int n = cost.length;

        int dp[] = new int[n];

        dp[0] = cost[0];
        dp[1] = cost[1];

        for (int i = 2; i < n; i++) {
            dp[i] = cost[i] + Math.min(dp[i - 1], dp[i - 2]);
        }

        int ans = Math.min(dp[n - 1], dp[n - 2]);
//Wrong statement
        System.out.println("Minimum Cost: " + ans);
        
    }
}