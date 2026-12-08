import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q09FirstRepeatingOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i < n; i++) { a[i] = in.nextInt(); counts.put(a[i], counts.getOrDefault(a[i], 0) + 1); }
        for (int x : a) if (counts.get(x) > 1) { System.out.println(x); return; }
        System.out.println(-1);
    }
}
