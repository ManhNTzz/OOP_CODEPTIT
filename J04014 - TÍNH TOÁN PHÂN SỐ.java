
import java.util.*;

// Cre by ManhNTzz
class PhanSo {
    private long x, y;

    public PhanSo() {
    }

    public PhanSo(long x, long y) {
        this.x = x;
        this.y = y;
        long g = this.gcd(x, y);
        this.x /= g;
        this.y /= g;
    }

    private long gcd(long a, long b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    public static PhanSo tinhC(PhanSo a, PhanSo b) {
        return new PhanSo((long) Math.pow(a.x * b.y + b.x * a.y, 2), (long) Math.pow(a.y * b.y, 2));
    }

    public static PhanSo tinhD(PhanSo a, PhanSo b, PhanSo c) {
        return new PhanSo(a.x * b.x * c.x, a.y * b.y * c.y);
    }

    @Override
    public String toString() {
        return x + "/" + y;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            PhanSo a = new PhanSo(sc.nextLong(), sc.nextLong());
            PhanSo b = new PhanSo(sc.nextLong(), sc.nextLong());
            PhanSo c = PhanSo.tinhC(a, b);
            System.out.println(c + " " + PhanSo.tinhD(a, b, c));
        }
    }
}
