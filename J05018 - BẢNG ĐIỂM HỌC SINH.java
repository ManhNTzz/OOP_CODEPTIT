
import java.util.*;
// Cre by ManhNTzz

class BangDiem implements Comparable<BangDiem> {

    private String id, name, loai;
    private double tb;

    public BangDiem(String id, String name, String diem) {
        this.id = id;
        this.name = name;
        this.loai = loai;
        String[] s = diem.split("\\s+");
        this.tb = (Double.parseDouble(s[0]) * 2
                + Double.parseDouble(s[1]) * 2 +
                Double.parseDouble(s[2]) +
                Double.parseDouble(s[3]) +
                Double.parseDouble(s[4]) +
                Double.parseDouble(s[5]) +
                Double.parseDouble(s[6]) +
                Double.parseDouble(s[7]) +
                Double.parseDouble(s[8]) +
                Double.parseDouble(s[9]));
        tb = Math.round(tb / 12 * 10) / 10.0;

        if (tb >= 9) {
            loai = "XUAT SAC";
        } else if (tb >= 8) {
            loai = "GIOI";
        } else if (tb >= 7) {
            loai = "KHA";
        } else if (tb >= 5) {
            loai = "TB";
        } else {
            loai = "YEU";
        }
    }

    @Override
    public String toString() {
        return id + " "
                + name + " "
                + String.format("%.1f", tb) + " "
                + loai;

    }

    @Override
    public int compareTo(BangDiem o) {
        if (o.tb == this.tb) {
            return this.id.compareTo(o.id);
        }
        return Double.compare(o.tb, this.tb);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<BangDiem> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new BangDiem(String.format("HS%02d", i), sc.nextLine(),
                    sc.nextLine()));
        }

        Collections.sort(arr);
        for (BangDiem x : arr) {
            System.out.println(x);
        }
    }
}
