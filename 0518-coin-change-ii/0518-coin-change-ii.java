class Solution {
    public int change(int amount, int[] coins) {
        int dp[][] = new int[coins.length][amount+1];

        for(int i = 0 ; i < dp.length ; i++){
            dp[i][0] = 1;
        }
        for(int j = 0 ; j < dp[0].length ; j++){
            if(j % coins[0] == 0)
                dp[0][j] = 1;
        }

        for(int i = 1 ; i < dp.length ; i++){
            for(int j = 1 ; j < dp[0].length ; j++){
                if(coins[i] > j){
                    dp[i][j] = dp[i-1][j];
                }
                else{
                    int exclude = dp[i-1][j];
                    int include = dp[i][j-coins[i]];

                    dp[i][j] = exclude + include;
                }
            }
        }

        return dp[dp.length-1][dp[0].length-1];
    }
}