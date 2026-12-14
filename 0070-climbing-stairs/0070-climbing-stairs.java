class Solution {
    public int climbStairs(int n) {
        if(n == 1 || n == 2) return n;
        return helper(n);
    }
    private int helper(int n) {
        int prev = 2;
        int prev_prev = 1;
        int ans = 0;
        for(int i = 3; i <= n ; i++) {
            ans = prev + prev_prev;
            prev_prev = prev;
            prev = ans;
        }

        return ans;
    }
}