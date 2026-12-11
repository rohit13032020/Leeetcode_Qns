class Solution {
    public int tribonacci(int n) {
        HashMap<Integer,Integer> dp = new HashMap<>();
        return Helper(n,dp);
    }
    public int Helper(int n,HashMap<Integer,Integer> dp) {
        if (n == 0) return 0;
        if (n == 1 || n == 2) return 1;

        if (dp.containsKey(n)) {
            return dp.get(n);
        }
        int result = Helper(n - 1,dp) + Helper(n - 2,dp) + Helper(n - 3,dp);
        dp.put(n,result);
        return result;
    }
}