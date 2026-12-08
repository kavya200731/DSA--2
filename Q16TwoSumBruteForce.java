import java.util.Scanner;

public class Q16TwoSumBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        int target = in.nextInt();
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++)
            if ((long) a[i] + a[j] == target) { System.out.println(a[i] + " " + a[j]); return; }
        System.out.println("Not found");
    }
}
