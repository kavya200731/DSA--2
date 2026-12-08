import java.util.Scanner;

public class Q03DigitSumBruteForce {
    public static void main(String[] args) {
        String s = new Scanner(System.in).next().replace("-", "");
        int sum = 0;
        for (char c : s.toCharArray()) sum += c - '0';
        System.out.println(sum);
    }
}
