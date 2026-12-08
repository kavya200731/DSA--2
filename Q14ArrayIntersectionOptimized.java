import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Q14ArrayIntersectionOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Set<Integer> values = new HashSet<>();
        for (int i = 0; i < n; i++) values.add(in.nextInt());
        int m = in.nextInt();
        Set<Integer> result = new HashSet<>();
        for (int i = 0; i < m; i++) { int x = in.nextInt(); if (values.contains(x)) result.add(x); }
        for (int x : result) System.out.print(x + " ");
        System.out.println();
    }
}
