
import java.util.Scanner;

// Cre by ManhNTzz

public class Main {

    public static boolean dk1(char[] a) {
        for (int i = 0; i < 4; i++) {
            if (a[i] >= a[i + 1])
                return false;
        }
        return true;
    }

    public static boolean dk2(char[] a) {
        for (int i = 0; i < 4; i++) {
            if (a[i] != a[i + 1])
                return false;
        }
        return true;
    }

    public static boolean dk3(char[] a) {
        return (a[0] == a[1] && a[1] == a[2] && (a[3] == a[4]));
    }

    public static boolean dk4(char[] a) {
        for (int i = 0; i < 5; i++) {
            if (a[i] != '6' && a[i] != '8')
                return false;
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.next();
            // Tách các số ra để dễ tính điều kiện
            String res = s.substring(5, 8) + s.substring(9, 11);
            char[] a = res.toCharArray();
            if (dk1(a) || dk2(a) || dk3(a) || dk4(a)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}
