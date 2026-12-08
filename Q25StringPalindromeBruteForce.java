import java.util.Scanner;

public class Q25StringPalindromeBruteForce {
    public static void main(String[] args) {
        String s = new Scanner(System.in).nextLine();
        System.out.println(s.equals(new StringBuilder(s).reverse().toString()));
    }
}
