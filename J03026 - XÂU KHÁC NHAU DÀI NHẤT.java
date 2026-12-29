
import java.util.Scanner;

// Ta chọn xâu con là xâu có độ dài dài hơn
// -> xâu còn lại không thể là cha của xâu con đó được
// Cre by ManhNTzz

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.next());
        while (t-- > 0) {
            String a = sc.next();
            String b = sc.next();
            if (a.equals(b)) {
                System.out.println("-1");
            } else {
                System.out.println(Math.max(a.length(), b.length()));
            }
        }
        sc.close();
    }
}