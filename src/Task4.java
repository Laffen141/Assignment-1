public class Task4 {
    static int calls;

    static long g(int n, int p, int q) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return g(n-1,p,q) + g(n-2,p,q);
    }

    public static void main(String[] args) {
        for (int[] pair : new int[][]{{0,1},{2,5}}) {
            for (int n : new int[]{5,10,15,20}) {
                calls = 0;
                long value = g(n,pair[0],pair[1]);
                System.out.printf("p=%d q=%d G(%d)=%d; calls=%d%n", pair[0],pair[1],n,value,calls);
            }
        }
    }
}
