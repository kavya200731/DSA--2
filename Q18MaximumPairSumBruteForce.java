import java.util.Scanner;

public class Q18MaximumPairSumBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        long max = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++)
            max = Math.max(max, (long) a[i] + a[j]);
        System.out.println(max);
    }
}
