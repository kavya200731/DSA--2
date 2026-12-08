import java.util.Scanner;

public class Q18MaximumPairSumOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        long largest = Long.MIN_VALUE, second = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            long x = in.nextInt();
            if (x > largest) { second = largest; largest = x; }
            else if (x > second) second = x;
        }
        System.out.println(largest + second);
    }
}
