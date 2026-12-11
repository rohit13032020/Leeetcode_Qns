class Solution {
    public int minCostClimbingStairs(int[] cost) {
        HashMap<Integer,Integer> dp = new HashMap<>();
        return Math.min(Helper(0,cost,dp),Helper(1,cost,dp));
    }
    private int Helper(int i , int[] cost, HashMap<Integer,Integer> dp) {
        if(i >= cost.length){
            return 0;
        }

        if(dp.containsKey(i)) {
            return dp.get(i);
        }

        int onestep = Helper(i+1,cost,dp);
        int twostep = Helper(i+2,cost,dp);
        int result = cost[i] + Math.min(onestep,twostep);

        dp.put(i,result);
        return result;
    }
}