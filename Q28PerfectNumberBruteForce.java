import java.util.Scanner;

public class Q28PerfectNumberBruteForce {
    public static void main(String[] args) {
        long n = new Scanner(System.in).nextLong(), sum = 0;
        for (long i = 1; i < n; i++) if (n % i == 0) sum += i;
        System.out.println(n > 1 && sum == n);
    }
}
