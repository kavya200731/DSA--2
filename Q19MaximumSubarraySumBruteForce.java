import java.util.Scanner;

public class Q19MaximumSubarraySumBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        long max = Long.MIN_VALUE;
        for (int start = 0; start < n; start++)
            for (int end = start; end < n; end++) {
                long sum = 0;
                for (int i = start; i <= end; i++) sum += a[i];
                max = Math.max(max, sum);
            }
        System.out.println(max);
    }
}
