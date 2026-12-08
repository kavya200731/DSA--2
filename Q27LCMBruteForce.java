import java.util.Scanner;

public class Q27LCMBruteForce {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long a = Math.abs(in.nextLong()), b = Math.abs(in.nextLong());
        if (a == 0 || b == 0) { System.out.println(0); return; }
        for (long candidate = Math.max(a, b); ; candidate++) {
            if (candidate % a == 0 && candidate % b == 0) { System.out.println(candidate); return; }
        }
    }
}
