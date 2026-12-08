import java.util.Scanner;

public class Q22FirstNonRepeatingOptimized {
    public static void main(String[] args) {
        String s = new Scanner(System.in).nextLine();
        int[] count = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < s.length(); i++) count[s.charAt(i)]++;
        for (int i = 0; i < s.length(); i++)
            if (count[s.charAt(i)] == 1) { System.out.println(s.charAt(i)); return; }
        System.out.println("Not found");
    }
}
