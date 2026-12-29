
import java.math.BigInteger;
import java.util.Scanner;

// Cre by ManhNTzz
// Số nguyên lớn dùng BigInteger

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            int max = Math.max(a.toString().length(), b.toString().length());
            String res = a.subtract(b).abs().toString();
            while (res.length() < max) {
                res = "0" + res;
            }
            System.out.println(res);
        }
        sc.close();
    }
}