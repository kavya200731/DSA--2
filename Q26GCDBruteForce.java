import java.util.Scanner;

public class Q26GCDBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long a = Math.abs(in.nextLong()), b = Math.abs(in.nextLong());
        long gcd = 0;
        for (long i = 1; i <= Math.min(a, b); i++) if (a % i == 0 && b % i == 0) gcd = i;
        System.out.println(gcd);
    }
}
