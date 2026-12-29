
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

    public PhanSo tinh_tong(PhanSo other) {
        PhanSo res = new PhanSo(
                this.x * other.y + other.x * this.y, this.y * other.y);
        return res;
    }

    @Override
    public String toString() {
        return x + "/" + y;
    }

}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PhanSo a = new PhanSo(sc.nextInt(), sc.nextInt());
        PhanSo b = new PhanSo(sc.nextInt(), sc.nextInt());
        System.out.println(a.tinh_tong(b));
        sc.close();
    }
}
