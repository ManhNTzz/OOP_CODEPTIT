
import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

// Cre by ManhNTzz
class CuaHang {
    private String id, name;
    private long gb, bh;

    public CuaHang(String id, String name, long gb, long bh) {
        this.id = id;
        this.name = name;
        this.gb = gb;
        this.bh = bh;
    }

    public long getBh() {
        return bh;
    }

    public long getGb() {
        return gb;
    }

}

class KhachHang implements Comparable<KhachHang> {
    private CuaHang x;
    private String id, name, dc, ma;
    private long sl, tien;
    private String ngaymua, han;
    private LocalDate c;

    public KhachHang(CuaHang x, String id, String name, String dc, String ma, long sl, String ngaymua) {
        this.id = id;
        this.x = x;
        this.name = name;
        this.dc = dc;
        this.ma = ma;
        this.sl = sl;
        LocalDate a = LocalDate.parse(ngaymua, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        c = a.plusMonths(x.getBh());
        han = c.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        tien = sl * x.getGb();
    }

    @Override
    public String toString() {
        return id + " " + name + " " + dc + " " + ma + " " + tien + " " + han;
    }

    @Override
    public int compareTo(KhachHang o) {
        if (this.c.equals(o.c)) {
            return this.id.compareTo(o.id);
        }
        return this.c.compareTo(o.c);
    }

}

public class J07049 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MUAHANG.in"));
        HashMap<String, CuaHang> map1 = new HashMap<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            String id = sc.nextLine();
            String name = sc.nextLine();
            long gb = Long.parseLong(sc.nextLine());
            long bh = Long.parseLong(sc.nextLine());
            map1.put(id, new CuaHang(id, name, gb, bh));
        }
        int t1 = Integer.parseInt(sc.nextLine());
        ArrayList<KhachHang> arr = new ArrayList<>();
        for (int i = 1; i <= t1; i++) {
            String id = String.format("KH%02d", i);
            String name = sc.nextLine();
            String dc = sc.nextLine();
            String ma = sc.nextLine();
            Long sl = Long.parseLong(sc.nextLine());
            String ngay = sc.nextLine();
            arr.add(new KhachHang(map1.get(ma), id, name, dc, ma, sl, ngay));
        }
        Collections.sort(arr);
        for (KhachHang x : arr) {
            System.out.println(x);
        }
    }
}