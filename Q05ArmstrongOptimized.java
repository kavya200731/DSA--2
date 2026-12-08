import java.util.Scanner;

public class Q05ArmstrongOptimized {
    public static void main(String[] args) {
        long n = new Scanner(System.in).nextLong();
        if (n < 0) { System.out.println(false); return; }
        int digits = Long.toString(n).length();
        long remaining = n, sum = 0;
        do {
            int digit = (int) (remaining % 10);
            long power = 1;
            for (int i = 0; i < digits; i++) power *= digit;
            sum += power;
            remaining /= 10;
        } while (remaining > 0);
        System.out.println(sum == n);
    }
}
