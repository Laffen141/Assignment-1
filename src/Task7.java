import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task7 {
    static long ways, calls;

    static void partitions(int remaining, int limit, List<Integer> parts) {
        calls++;
        if (remaining == 0) {
            ways++;
            System.out.println(parts);
            return;
        }
        for (int part = Math.min(remaining,limit); part >= 1; part--) {
            parts.add(part);
            partitions(remaining-part,part,parts);
            parts.remove(parts.size()-1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter positive integers up to 3 numbers");
        for (int i = 0; i < 3; i++) {
            int n = input.nextInt();
            if (n <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }
            ways = calls = 0;
            partitions(n,n,new ArrayList<>());
            System.out.printf("n=%d partitions=%d calls=%d%n",n,ways,calls);
        }
    }
}
