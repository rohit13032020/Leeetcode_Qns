class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;

        for(int num : nums) {
            sum = sum + num;
        }
        if(sum % 2 != 0) return false;
        sum = sum / 2;

        Boolean[][] dp = new Boolean[n+1][sum+1]; 
        return Helper(nums,n,sum,dp);
    }
    private boolean Helper(int[] arr,int n , int sum,Boolean[][] dp) {
        if(sum == 0) return true;
        if(n == 0) return false;
        if(dp[n][sum] != null) {
            return dp[n][sum];
        }
        if(arr[n-1] <= sum) {
           boolean yes = Helper(arr,n-1,sum - arr[n-1],dp);
           boolean no = Helper(arr,n-1,sum,dp);
           return dp[n][sum] = yes || no;
        } else {
            return dp[n][sum] = Helper(arr,n-1,sum,dp);
           
        }
    }
}