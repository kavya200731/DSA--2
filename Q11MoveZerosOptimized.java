import java.util.Scanner;

public class Q11MoveZerosOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(), next = 0;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        for (int x : a) if (x != 0) a[next++] = x;
        while (next < n) a[next++] = 0;
        for (int i = 0; i < n; i++) System.out.print((i == 0 ? "" : " ") + a[i]);
        System.out.println();
    }
}
