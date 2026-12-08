import java.util.Scanner;

public class Q13RemoveSortedDuplicatesBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(), size = 0;
        int[] a = new int[n], unique = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        for (int x : a) {
            boolean exists = false;
            for (int i = 0; i < size; i++) if (unique[i] == x) exists = true;
            if (!exists) unique[size++] = x;
        }
        System.out.println(size);
        for (int i = 0; i < size; i++) System.out.print((i == 0 ? "" : " ") + unique[i]);
        System.out.println();
    }
}
