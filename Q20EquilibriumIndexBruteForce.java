import java.util.Scanner;

public class Q20EquilibriumIndexBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        for (int i = 0; i < n; i++) {
            long left = 0, right = 0;
            for (int j = 0; j < i; j++) left += a[j];
            for (int j = i + 1; j < n; j++) right += a[j];
            if (left == right) { System.out.println(i); return; }
        }
        System.out.println(-1);
    }
}
