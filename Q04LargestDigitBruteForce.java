import java.util.Scanner;

public class Q04LargestDigitBruteForce {
    public static void main(String[] args) {
        String s = new Scanner(System.in).next().replace("-", "");
        int[] digits = new int[s.length()];
        for (int i = 0; i < s.length(); i++) digits[i] = s.charAt(i) - '0';
        int max = 0;
        for (int digit : digits) max = Math.max(max, digit);
        System.out.println(max);
    }
}
