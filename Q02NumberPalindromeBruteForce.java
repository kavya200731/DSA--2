import java.util.Scanner;

public class Q02NumberPalindromeBruteForce {
    public static void main(String[] args) {
        long n = new Scanner(System.in).nextLong();
        String s = Long.toString(n);
        System.out.println(s.equals(new StringBuilder(s).reverse().toString()));
    }
}
