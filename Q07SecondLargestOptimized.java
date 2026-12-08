import java.util.Scanner;

public class Q07SecondLargestOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Integer largest = null, second = null;
        for (int i = 0; i < n; i++) {
            int x = in.nextInt();
            if (largest == null || x > largest) { second = largest; largest = x; }
            else if (x != largest && (second == null || x > second)) second = x;
        }
        System.out.println(second == null ? "Not found" : second);
    }
}
