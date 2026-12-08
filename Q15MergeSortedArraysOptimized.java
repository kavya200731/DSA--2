import java.util.Scanner;

public class Q15MergeSortedArraysOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(), m = in.nextInt();
        int[] a = new int[n], b = new int[m];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        for (int i = 0; i < m; i++) b[i] = in.nextInt();
        int i = 0, j = 0;
        while (i < n || j < m) {
            int x = j == m || (i < n && a[i] <= b[j]) ? a[i++] : b[j++];
            System.out.print(x + (i == n && j == m ? "\n" : " "));
        }
        if (n + m == 0) System.out.println();
    }
}
