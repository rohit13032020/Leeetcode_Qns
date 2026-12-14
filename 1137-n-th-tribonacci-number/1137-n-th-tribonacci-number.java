class Solution {
    public int tribonacci(int n) {
        if (n == 0) return 0;
        if (n == 1 || n == 2) return 1;
        return Helper(n);
    }
    public int Helper(int n) {
        int prev_3 = 0;
        int prev_2 = 1;
        int prev_1 = 1;
        int ans = 0;
        for(int i = 3; i <= n; i++) {
          ans = prev_3 + prev_2 + prev_1;
          prev_3 = prev_2;
          prev_2 = prev_1;
          prev_1 = ans;
        }
        
        return ans;
    }
}