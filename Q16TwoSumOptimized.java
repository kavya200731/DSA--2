import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Q16TwoSumOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        int target = in.nextInt();
        Set<Integer> seen = new HashSet<>();
        for (int x : a) {
            long complement = (long) target - x;
            if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE
                    && seen.contains((int) complement)) {
                System.out.println((int) complement + " " + x);
                return;
            }
            seen.add(x);
        }
        System.out.println("Not found");
    }
}
