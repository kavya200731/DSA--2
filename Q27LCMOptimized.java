import java.util.Scanner;

public class Q27LCMOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long a = Math.abs(in.nextLong()), b = Math.abs(in.nextLong());
        long x = a, y = b;
        while (y != 0) { long remainder = x % y; x = y; y = remainder; }
        System.out.println(a == 0 || b == 0 ? 0 : (a / x) * b);
    }
}
