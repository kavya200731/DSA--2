import java.util.Scanner;

public class Q11MoveZerosBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n], result = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        int k = 0;
        for (int x : a) if (x != 0) result[k++] = x;
        print(result);
    }
    private static void print(int[] a) {
        for (int i = 0; i < a.length; i++) System.out.print((i == 0 ? "" : " ") + a[i]);
        System.out.println();
    }
}
