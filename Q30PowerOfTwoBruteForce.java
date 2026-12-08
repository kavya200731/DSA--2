import java.util.Scanner;

public class Q30PowerOfTwoBruteForce {
    public static void main(String[] args) {
        long n = new Scanner(System.in).nextLong();
        if (n <= 0) { System.out.println(false); return; }
        while (n % 2 == 0) n /= 2;
        System.out.println(n == 1);
    }
}
