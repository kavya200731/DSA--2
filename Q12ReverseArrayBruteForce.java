import java.util.Scanner;

public class Q12ReverseArrayBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n], reversed = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        for (int i = 0; i < n; i++) reversed[i] = a[n - 1 - i];
        for (int i = 0; i < n; i++) System.out.print((i == 0 ? "" : " ") + reversed[i]);
        System.out.println();
    }
}
