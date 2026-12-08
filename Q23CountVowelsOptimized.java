import java.util.Scanner;

public class Q23CountVowelsOptimized {
    public static void main(String[] args) {
        String s = new Scanner(System.in).nextLine().toLowerCase();
        int count = 0;
        for (int i = 0; i < s.length(); i++)
            if ("aeiou".indexOf(s.charAt(i)) >= 0) count++;
        System.out.println(count);
    }
}
