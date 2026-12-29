
import java.util.*;

// Cre by ManhNTzz
class SoPhuc {
    private int thuc, ao;

    public SoPhuc() {
    }

    public SoPhuc(int thuc, int ao) {
        this.thuc = thuc;
        this.ao = ao;
    }

    public static SoPhuc tinhC(SoPhuc a, SoPhuc b) {
        return new SoPhuc((a.thuc + b.thuc) * a.thuc - (a.ao + b.ao) * a.ao,
                (a.thuc + b.thuc) * a.ao + a.thuc * (a.ao + b.ao));
    }

    public static SoPhuc tinhD(SoPhuc a, SoPhuc b) {
        return new SoPhuc((int) Math.pow((a.thuc + b.thuc), 2) - (int) Math.pow(a.ao + b.ao, 2),
                2 * (a.thuc + b.thuc) * (a.ao + b.ao));
    }

    @Override
    public String toString() {
        return thuc + " + " + ao + "i";
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            SoPhuc a = new SoPhuc(sc.nextInt(), sc.nextInt());
            SoPhuc b = new SoPhuc(sc.nextInt(), sc.nextInt());
            System.out.println(SoPhuc.tinhC(a, b) + ", " + SoPhuc.tinhD(a, b));
        }
    }
}
