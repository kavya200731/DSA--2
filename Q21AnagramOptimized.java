import java.util.Scanner;

public class Q21AnagramOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String a = in.nextLine(), b = in.nextLine();
        if (a.length() != b.length()) { System.out.println(false); return; }
        int[] count = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < a.length(); i++) { count[a.charAt(i)]++; count[b.charAt(i)]--; }
        for (int x : count) if (x != 0) { System.out.println(false); return; }
        System.out.println(true);
    }
}
