package recursion;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//



public class Fibo {
    public Fibo() {
        super();
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(fib(n));
    }

    public static int fibDp(int n, int[] dp) {
        if (n <= 1) {
            return n;
        } else {
            return dp[n] != 0 ? dp[n] : (dp[n] = fib(n - 1) + fib(n - 2));
        }
    }

    public static int fib(int n) {
        return n <= 1 ? n : fib(n - 1) + fib(n - 2);
    }

    public static int fiboIterate(int[] dp, int n) {
        dp[0] = 0;
        dp[1] = 1;

        for(int i = 2; i <= n; ++i) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    public static int fibowithoutArrayDp(int n) {
        int index = 0;
        int sum = 0;
        int curr = 1;

        for(int prev = 0; index <= n - 2; ++index) {
            sum = prev + curr;
            prev = curr;
            curr = sum;
        }

        return sum;
    }
}

