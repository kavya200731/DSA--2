import java.util.Arrays;
import java.util.Scanner;

public class Q07SecondLargestBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        Arrays.sort(a);
        int i = n - 1;
        while (i > 0 && a[i] == a[i - 1]) i--;
        System.out.println(i == 0 ? "Not found" : a[i - 1]);
    }
}
