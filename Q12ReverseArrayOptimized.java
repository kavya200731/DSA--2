import java.util.Scanner;

public class Q12ReverseArrayOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        for (int left = 0, right = n - 1; left < right; left++, right--) {
            int temp = a[left]; a[left] = a[right]; a[right] = temp;
        }
        for (int i = 0; i < n; i++) System.out.print((i == 0 ? "" : " ") + a[i]);
        System.out.println();
    }
}
