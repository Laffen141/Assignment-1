public class Task3 {
    static int linearCalls, fastCalls;

    static long linear(int a, int n, int mod) {
        linearCalls++;
        if (n == 0) return 1 % mod;
        return linear(a, n - 1, mod) * a % mod;
    }

    static long fast(int a, int n, int mod) {
        fastCalls++;
        if (n == 0) return 1 % mod;
        long half = fast(a, n / 2, mod);
        long square = half * half % mod;
        return n % 2 == 0 ? square : square * a % mod;
    }

    public static void main(String[] args) {
        int x = 1288;
        System.out.printf("3^%d mod 1000: %d, %d%n", x, linear(3,x,1000), fast(3,x,1000));
        System.out.println("n | predicted calls (linear, fast) | measured calls");
        for (int n : new int[]{10,100,1000}) {
            linearCalls = fastCalls = 0;
            linear(3,n,1000);
            fast(3,n,1000);
            int fastPrediction = Integer.SIZE - Integer.numberOfLeadingZeros(n) + 1;
            System.out.printf("%d | %d, %d | %d, %d%n", n, n+1, fastPrediction, linearCalls, fastCalls);
        }
    }
}
