import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q10FrequencyOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i < n; i++) counts.merge(in.nextInt(), 1, Integer::sum);
        int q = in.nextInt();
        while (q-- > 0) System.out.println(counts.getOrDefault(in.nextInt(), 0));
    }
}
