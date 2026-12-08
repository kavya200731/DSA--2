import java.util.Scanner;

public class Q30PowerOfTwoOptimized {
    public static void main(String[] args) {
        long n = new Scanner(System.in).nextLong();
        System.out.println(n > 0 && (n & (n - 1)) == 0);
    }
}
