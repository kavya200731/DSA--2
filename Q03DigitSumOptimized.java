import java.util.Scanner;

public class Q03DigitSumOptimized {
    public static void main(String[] args) {
        long n = Math.abs(new Scanner(System.in).nextLong());
        long sum = 0;
        do { sum += n % 10; n /= 10; } while (n > 0);
        System.out.println(sum);
    }
}
