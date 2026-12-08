import java.util.Scanner;

public class Q10FrequencyBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        int q = in.nextInt();
        while (q-- > 0) {
            int target = in.nextInt(), count = 0;
            for (int x : a) if (x == target) count++;
            System.out.println(count);
        }
    }
}
