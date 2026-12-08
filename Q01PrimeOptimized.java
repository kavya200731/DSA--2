import java.util.Scanner;

public class Q01PrimeOptimized {
    public static void main(String[] args) {
        long n = new Scanner(System.in).nextLong();
        boolean prime = n >= 2;
        for (long i = 2; i <= n / i && prime; i++) {
            if (n % i == 0) prime = false;
        }
        System.out.println(prime);
    }
}
