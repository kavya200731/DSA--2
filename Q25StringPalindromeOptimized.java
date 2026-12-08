import java.util.Scanner;

public class Q25StringPalindromeOptimized {
    public static void main(String[] args) {
        String s = new Scanner(System.in).nextLine();
        int left = 0, right = s.length() - 1;
        while (left < right && s.charAt(left) == s.charAt(right)) { left++; right--; }
        System.out.println(left >= right);
    }
}
