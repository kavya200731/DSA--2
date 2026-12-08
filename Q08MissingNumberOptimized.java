import java.util.Scanner;

public class Q08MissingNumberOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long n = in.nextLong(), sum = 0;
        for (long i = 0; i < n - 1; i++) sum += in.nextLong();
        System.out.println(n * (n + 1) / 2 - sum);
    }
}
