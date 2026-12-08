import java.util.Scanner;

public class Q02NumberPalindromeOptimized {
    public static void main(String[] args) {
        long n = new Scanner(System.in).nextLong();
        if (n < 0) { System.out.println(false); return; }
        long remaining = n;
        boolean palindrome = true;
        while (remaining >= 10 && palindrome) {
            long divisor = 1;
            while (remaining / divisor >= 10) divisor *= 10;
            if (remaining / divisor != remaining % 10) palindrome = false;
            remaining = (remaining % divisor) / 10;
        }
        System.out.println(palindrome);
    }
}
