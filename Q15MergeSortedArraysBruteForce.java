import java.util.Arrays;
import java.util.Scanner;

public class Q15MergeSortedArraysBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] merged = new int[n + in.nextInt()];
        for (int i = 0; i < n; i++) merged[i] = in.nextInt();
        int m = merged.length - n;
        for (int i = n; i < n + m; i++) merged[i] = in.nextInt();
        Arrays.sort(merged);
        for (int i = 0; i < merged.length; i++) System.out.print((i == 0 ? "" : " ") + merged[i]);
        System.out.println();
    }
}
