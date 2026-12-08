import java.util.Scanner;

public class Q04LargestDigitOptimized {
    public static void main(String[] args) {
        long n = Math.abs(new Scanner(System.in).nextLong());
        int max = 0;
        do { max = Math.max(max, (int) (n % 10)); n /= 10; } while (n > 0);
        System.out.println(max);
    }
}
