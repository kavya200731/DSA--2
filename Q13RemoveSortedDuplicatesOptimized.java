import java.util.Scanner;

public class Q13RemoveSortedDuplicatesOptimized {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        int size = 0;
        for (int x : a) if (size == 0 || a[size - 1] != x) a[size++] = x;
        System.out.println(size);
        for (int i = 0; i < size; i++) System.out.print((i == 0 ? "" : " ") + a[i]);
        System.out.println();
    }
}
