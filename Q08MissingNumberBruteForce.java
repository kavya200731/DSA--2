import java.util.Scanner;

public class Q08MissingNumberBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n - 1];
        for (int i = 0; i < n - 1; i++) a[i] = in.nextInt();
        for (int x = 1; x <= n; x++) {
            boolean found = false;
            for (int value : a) if (value == x) found = true;
            if (!found) { System.out.println(x); return; }
        }
    }
}
