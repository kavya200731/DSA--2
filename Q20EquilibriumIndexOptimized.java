import java.util.Scanner;

public class Q20EquilibriumIndexOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        long total = 0;
        for (int i = 0; i < n; i++) { a[i] = in.nextInt(); total += a[i]; }
        long left = 0;
        for (int i = 0; i < n; i++) {
            if (left == total - left - a[i]) { System.out.println(i); return; }
            left += a[i];
        }
        System.out.println(-1);
    }
}
