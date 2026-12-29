
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

// Cre by ManhNTzz
class GiangVien {
    private String id, name;

    public GiangVien(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }

}

class GioChuan {
    private GiangVien a;
    private double gio;

    public GioChuan(GiangVien a, double gio) {
        this.a = a;
        this.gio = gio;
    }

    public void conggio(double x) {
        this.gio += x;
    }

    @Override
    public String toString() {
        return a + "" + String.format("%.2f", gio);
    }

}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("GIANGVIEN.in"));
        int t = Integer.parseInt(sc.nextLine());
        LinkedHashMap<String, GiangVien> lk = new LinkedHashMap<>();
        HashMap<String, GioChuan> map = new LinkedHashMap<>();
        for (int i = 1; i <= t; i++) {
            String a[] = sc.nextLine().trim().split("\\s+");
            String id = a[0];
            String name = "";
            for (int c = 1; c < a.length; c++) {
                name += a[c] + " ";
            }
            lk.put(id, new GiangVien(id, name));
            map.put(a[0], new GioChuan(new GiangVien(id, name), 0.0));
        }
        sc = new Scanner(new File("GIOCHUAN.in"));
        int t1 = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t1; i++) {
            String a[] = sc.nextLine().trim().split("\\s+");
            String id = a[0];
            double gio = Double.parseDouble(a[2]);
            map.get(id).conggio(gio);
        }
        for (String x : lk.keySet()) {
            System.out.println(map.get(x));
        }
    }
}