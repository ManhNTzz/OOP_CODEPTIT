
import java.util.*;

// Cre by ManhNTzz
class GiangVien implements Comparable<GiangVien> {
    private String id, name, mon, ss;

    private String nganh(String s) {
        String a[] = s.toUpperCase().split("\\s+");
        String res = "";
        for (String x : a) {
            res += x.charAt(0);
        }
        return res;
    }

    private String ten(String s) {
        String a[] = s.toLowerCase().split("\\s+");

        return a[a.length - 1];
    }

    public GiangVien(String id, String name, String mon) {
        this.id = id;
        this.name = name;
        this.mon = nganh(mon);
        ss = ten(name);
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " + mon;
    }

    @Override
    public int compareTo(GiangVien o) {
        if (o.ss.equals(this.ss)) {
            return this.id.compareTo(o.id);
        }
        return this.ss.compareTo(o.ss);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<GiangVien> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new GiangVien(
                    String.format("GV%02d", i),
                    sc.nextLine(),
                    sc.nextLine()));
        }
        Collections.sort(arr);
        for (GiangVien x : arr) {
            System.out.println(x);
        }
    }
}