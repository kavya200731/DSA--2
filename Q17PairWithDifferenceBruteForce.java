import java.util.Scanner;

public class Q17PairWithDifferenceBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        long k = Math.abs(in.nextLong());
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++)
            if (Math.abs((long) a[i] - a[j]) == k) { System.out.println(true); return; }
        System.out.println(false);
    }
}
