import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Q17PairWithDifferenceOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        Set<Integer> seen = new HashSet<>();
        long k = in.nextLong();
        if (k < 0) k = -k;
        boolean found = false;
        for (int x : a) {
            long lower = (long) x - k, upper = (long) x + k;
            if (k == 0 ? seen.contains(x)
                    : (lower >= Integer.MIN_VALUE && seen.contains((int) lower))
                    || (upper <= Integer.MAX_VALUE && seen.contains((int) upper))) found = true;
            seen.add(x);
        }
        System.out.println(found);
    }
}
