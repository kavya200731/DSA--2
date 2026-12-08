import java.util.Scanner;

public class Q21AnagramBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String a = in.nextLine(), b = in.nextLine();
        boolean anagram = a.length() == b.length();
        for (int i = 0; i < a.length() && anagram; i++) {
            int first = 0, second = 0;
            for (int j = 0; j < a.length(); j++) {
                if (a.charAt(j) == a.charAt(i)) first++;
                if (b.charAt(j) == a.charAt(i)) second++;
            }
            if (first != second) anagram = false;
        }
        System.out.println(anagram);
    }
}
