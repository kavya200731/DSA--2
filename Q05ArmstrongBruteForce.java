import java.util.Scanner;

public class Q05ArmstrongBruteForce {
    public static void main(String[] args) {
        long n = new Scanner(System.in).nextLong();
        if (n < 0) { System.out.println(false); return; }
        String s = Long.toString(n);
        int[] digits = new int[s.length()];
        for (int i = 0; i < s.length(); i++) digits[i] = s.charAt(i) - '0';
        long sum = 0;
        for (int digit : digits) sum += power(digit, digits.length);
        System.out.println(sum == n);
    }
    private static long power(int base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) result *= base;
        return result;
    }
}
