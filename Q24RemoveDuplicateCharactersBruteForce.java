import java.util.Scanner;

public class Q24RemoveDuplicateCharactersBruteForce {
    public static void main(String[] args) {
        String s = new Scanner(System.in).nextLine();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            boolean seen = false;
            for (int j = 0; j < result.length(); j++)
                if (result.charAt(j) == s.charAt(i)) seen = true;
            if (!seen) result.append(s.charAt(i));
        }
        System.out.println(result);
    }
}
