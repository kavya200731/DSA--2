import java.util.Scanner;

public class Q28PerfectNumberOptimized {
    public static void main(String[] args) {
        long n = new Scanner(System.in).nextLong(), sum = n > 1 ? 1 : 0;
        for (long i = 2; i <= n / i; i++) if (n % i == 0) {
            sum += i;
            if (i != n / i) sum += n / i;
        }
        System.out.println(n > 1 && sum == n);
    }
}
