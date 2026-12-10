class Solution {
    public int fib(int n) {
        HashMap<Integer,Integer> dp = new HashMap<>();

        return slove(n,dp);
    }
    private int slove(int n , HashMap<Integer,Integer> dp) {
        if (n <= 1) return n;

        if(dp.containsKey(n)) {
            return dp.get(n);
        }

        int result = slove(n-1,dp) + slove(n-2,dp);

        dp.put(n,result);

        return result;
    }
}