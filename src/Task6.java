public class Task6 {
    static int disk3Moves;

    static int hanoi(int n, char from, char to, char spare, boolean print) {
        if (n == 0) return 0;
        int first = hanoi(n-1,from,spare,to,print);
        if (print) System.out.printf("Disk %d: %c -> %c%n", n,from,to);
        if (n == 3) disk3Moves++;
        return first + 1 + hanoi(n-1,spare,to,from,print);
    }

    public static void main(String[] args) {
        System.out.println("Total moves: " + hanoi(4,'A','C','B',true));
        for (int n = 1; n <= 6; n++)
            System.out.printf("n=%d moves=%d%n", n,hanoi(n,'A','C','B',false));
        disk3Moves = 0;
        hanoi(10,'A','C','B',false);
        System.out.println("Moves of disk 3: " + disk3Moves);
    }
}
