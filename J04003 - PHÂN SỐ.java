
import java.util.Scanner;

// Cre by ManhNTzz
class PhanSo {
    private long x, y;

    public PhanSo(long x, long y) {
        long gcd = _gcd(x, y);
        this.x = x / gcd;
        this.y = y / gcd;
    }

    private long _gcd(long x, long y) {
        if (y == 0)
            return x;
        return _gcd(y, x % y);
    }

    @Override
    public String toString() {
        return x + "/" + y;
    }

}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        long x = sc.nextLong(), y = sc.nextLong();
        PhanSo a = new PhanSo(x, y);
        System.out.println(a);
        sc.close();
    }
}
