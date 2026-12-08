import java.util.Scanner;

public class Q14ArrayIntersectionBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        int m = in.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++) b[i] = in.nextInt();
        boolean[] used = new boolean[m];
        for (int i = 0; i < n; i++) {
            boolean alreadyPrinted = false;
            for (int previous = 0; previous < i; previous++)
                if (a[previous] == a[i]) alreadyPrinted = true;
            if (!alreadyPrinted) for (int j = 0; j < m; j++)
                if (a[i] == b[j] && !used[j]) { System.out.print(a[i] + " "); used[j] = true; break; }
        }
        System.out.println();
    }
}
