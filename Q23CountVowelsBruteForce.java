import java.util.Scanner;

public class Q23CountVowelsBruteForce {
    public static void main(String[] args) {
        String s = new Scanner(System.in).nextLine().toLowerCase();
        int count = 0;
        for (int i = 0; i < s.length(); i++)
            for (char vowel : new char[]{'a', 'e', 'i', 'o', 'u'})
                if (s.charAt(i) == vowel) count++;
        System.out.println(count);
    }
}
