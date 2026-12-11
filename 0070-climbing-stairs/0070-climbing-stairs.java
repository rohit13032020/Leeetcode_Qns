class Solution {
    public int climbStairs(int n) {
        HashMap<Integer,Integer> dp = new HashMap<>();
        return helper(n,dp);
    }
    private int helper(int n,HashMap<Integer,Integer> dp) {
        if(n == 1) return 1;
        if(n == 2) return 2;
        // check it in by hashmap
        if(dp.containsKey(n)) {
            return dp.get(n);
        }

        int result = helper(n-1,dp) + helper(n-2,dp);
        dp.put(n,result);
        return result;
    }
}