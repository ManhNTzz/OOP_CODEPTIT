
import java.util.Scanner;

// Cre by ManhNTzz

public class Main {

    // Đếm số cặp bất đối xứng nếu thỏa mãn = 1 thì ok.
    // dem = 0 thỏa mãn khi độ dài xâu là số lẻ

    private static boolean check(String s) {
        char[] a = s.toCharArray();
        int dem = 0;
        for (int i = 0; i < s.length() / 2; i++) {
            if (a[i] != a[s.length() - i - 1]) {
                dem++;
            }
        }
        return dem == 1 || (dem == 0 && s.length() % 2 != 0);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String s = sc.nextLine();
            System.out.println(check(s) ? "YES" : "NO");
        }
        sc.close();
    }
}