
import java.util.*;

// Cre by ManhNTzz
class QuanAo {
    private String id, name;
    private long l1, l2;

    public QuanAo(String id, String name, long l1, long l2) {
        this.id = id;
        this.name = name;
        this.l1 = l1;
        this.l2 = l2;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getL1() {
        return l1;
    }

    public long getL2() {
        return l2;
    }

}

class HoaDon {
    private QuanAo a;
    private String id;
    private long sl, gg, tien;

    public HoaDon(QuanAo a, String id, long sl) {
        this.a = a;
        this.id = id;
        this.sl = sl;
        if (id.substring(2, 3).equals("1")) {
            tien = sl * a.getL1();
        } else if (id.substring(2, 3).equals("2")) {
            tien = sl * a.getL2();
        }
        if (sl >= 150) {
            gg = tien * 50 / 100;
        } else if (sl >= 100) {
            gg = tien * 30 / 100;
        } else if (sl >= 50) {
            gg = tien * 15 / 100;
        } else
            gg = 0;
        tien = tien - gg;
    }

    @Override
    public String toString() {
        return id + " " + a.getName() + " " + gg + " " + tien;
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, QuanAo> map = new HashMap<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            String id = sc.nextLine();
            String name = sc.nextLine();
            Long l1 = Long.parseLong(sc.nextLine());
            Long l2 = Long.parseLong(sc.nextLine());
            map.put(id, new QuanAo(id, name, l1, l2));
        }
        int t1 = Integer.parseInt(sc.nextLine());
        ArrayList<HoaDon> arr = new ArrayList<>();
        for (int i = 1; i <= t1; i++) {
            String a[] = sc.nextLine().trim().split(" ");
            String id = String.format("%s-%03d", a[0], i);
            String key = a[0].substring(0, 2);
            Long sl = Long.parseLong(a[1]);
            arr.add(new HoaDon(map.get(key), id, sl));
        }
        for (HoaDon x : arr) {
            System.out.println(x);
        }
    }
}