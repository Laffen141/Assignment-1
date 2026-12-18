import java.util.Scanner;

public class Task2 {
    static int maximum(int[] values, int length) {
        if (length == 1) return values[0];
        return Math.max(values[length - 1], maximum(values, length - 1));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the array size");
        int n = input.nextInt();
        if (n <= 0) {
            System.out.println("Must be at least one");
            return;
        }
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(maximum(values, n));
    }
}
