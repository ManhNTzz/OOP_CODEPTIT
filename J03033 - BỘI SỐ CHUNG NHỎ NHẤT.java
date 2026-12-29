
import java.util.Scanner;
import java.math.BigInteger;

// Trong Java, thư viện chuẩn hỗ trợ sẵn lớp java.math.BigInteger với đầy đủ các phép toán số lớn
// Sử dụng công thức lcm(a, b) = a * b / gcd(a, b)
// Sử dụng BigInteger, nhớ phải khai báo import java.math.BigInteger
// Cre by ManhNTzz

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            System.out.println(a.multiply(b).divide(a.gcd(b)));
        }
        sc.close();
    }
}