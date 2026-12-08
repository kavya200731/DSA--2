import java.util.Scanner;

public class Q24RemoveDuplicateCharactersOptimized {
    public static void main(String[] args) {
        String s = new Scanner(System.in).nextLine();
        boolean[] seen = new boolean[Character.MAX_VALUE + 1];
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!seen[c]) { seen[c] = true; result.append(c); }
        }
        System.out.println(result);
    }
}
