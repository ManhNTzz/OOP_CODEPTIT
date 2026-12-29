
import java.util.*;

// Cre by ManhNTzz
class GiangVien {
    private String id, name, mon;

    public String CH(String s) {
        String[] a = s.toUpperCase().split("\\s+");
        String res = "";
        for (String x : a) {
            res += x.charAt(0);
        }
        return res;
    }

    public GiangVien(String id, String name, String mon) {
        this.id = id;
        this.name = name;
        this.mon = CH(mon);
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                mon;
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<GiangVien> arr = new ArrayList<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            String name = sc.nextLine();
            String mon = sc.nextLine();

            arr.add(new GiangVien(String.format("GV%02d", i), name, mon));
        }
        int q = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= q; i++) {
            String name = sc.nextLine();
            System.out.println(String.format("DANH SACH GIANG VIEN THEO TU KHOA %s:", name));
            for (GiangVien x : arr) {
                if (x.getName().toLowerCase().contains(name.toLowerCase())) {
                    System.out.println(x);
                }
            }
        }
    }
}