
import java.util.*;

// Cre by ManhNTzz
class HoaDon implements Comparable<HoaDon> {
    private String id, name;
    private long soluong, dongia, chietkhau, thanhtoan;

    public HoaDon(String id, String name, long soluong, long dongia, long chietkhau) {
        this.id = id;
        this.name = name;
        this.soluong = soluong;
        this.dongia = dongia;
        this.chietkhau = chietkhau;
        this.thanhtoan = dongia * soluong - chietkhau;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                soluong + " " +
                dongia + " " +
                chietkhau + " " +
                thanhtoan;
    }

    @Override
    public int compareTo(HoaDon o) {
        return Long.compare(o.thanhtoan, this.thanhtoan);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<HoaDon> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new HoaDon(sc.nextLine(), sc.nextLine(), Long.parseLong(sc.nextLine()),
                    Long.parseLong(sc.nextLine()), Long.parseLong(sc.nextLine())));
        }
        Collections.sort(arr);
        for (HoaDon x : arr) {
            System.out.println(x);
        }
        sc.close();
    }
}