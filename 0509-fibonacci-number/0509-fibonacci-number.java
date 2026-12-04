class Solution {
    static int[] memo;
    static int fibo(int n){
        if(memo[n] != -1){
            return memo[n];
        }
        if(n == 0 || n == 1){
            memo[n] = n;
            return n;
        }
        int val = fibo(n-1) + fibo(n-2);
        memo[n] = val;
        return val;
    }
    public int fib(int n) {
        memo = new int[n+1];
        Arrays.fill(memo , -1);
        return fibo(n);
    }
}