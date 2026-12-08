import java.util.Scanner;

public class Q26GCDOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long a = Math.abs(in.nextLong()), b = Math.abs(in.nextLong());
        while (b != 0) { long remainder = a % b; a = b; b = remainder; }
        System.out.println(a);
    }
}
