import java.util.Scanner;

public class Q06DuplicateElementsBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        boolean duplicate = false;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (a[i] == a[j]) duplicate = true;
        System.out.println(duplicate);
    }
}
