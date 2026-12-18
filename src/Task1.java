public class Task1 {
    static int digitSum(int n, int base) {
        if (n == 0) return 0;
        return n % base + digitSum(n / base, base);
    }

    public static void main(String[] args) {
        int x = 1288;
        System.out.println(digitSum(x, 10));
        System.out.println(digitSum(x, 2));
    }
}
