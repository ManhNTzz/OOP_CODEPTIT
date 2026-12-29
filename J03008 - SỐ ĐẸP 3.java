
import java.util.*;

// Cre by ManhNTzz

public class Main {

    private static boolean check(String s) {
        char[] a = s.toCharArray();
        int sum = 0;
        for (int i = 0; i < s.length() / 2; i++) {
            if (a[i] != a[s.length() - i - 1]) {
                return false;
            }
            if (a[i] != '2' && a[i] != '3' && a[i] != '5' && a[i] != '7') {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.next();
            System.out.println(check(s) ? "YES" : "NO");
        }
        sc.close();
    }
}