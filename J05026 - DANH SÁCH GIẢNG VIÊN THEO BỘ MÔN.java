
import java.util.*;

// Cre by ManhNTzz
class GiangVien {
    private String id, name, mon;

    public GiangVien(String id, String name, String mon) {
        this.id = id;
        this.name = name;
        this.mon = "";
        for (String s : mon.split("\\s+")) {
            this.mon += s.substring(0, 1).toUpperCase();
        }
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                mon;
    }

}

public class Main {

    public static String convert_mon(String mon) {
        String[] s = mon.toUpperCase().split("\\s+");
        String res = "";
        for (String x : s) {
            res += x.charAt(0);
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<String, ArrayList<GiangVien>> link = new LinkedHashMap<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            String name = sc.nextLine();
            String id = String.format("GV%02d", i);
            String lop = sc.nextLine();
            if (!link.containsKey(lop)) {
                link.put(lop, new ArrayList<>());
            }
            link.get(lop).add(new GiangVien(id, name, lop));
        }
        int q = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= q; i++) {
            String mon = sc.nextLine();
            System.out.println(String.format("DANH SACH GIANG VIEN BO MON %s:", convert_mon(mon)));
            for (GiangVien x : link.get(mon)) {
                System.out.println(x);
            }
        }
    }
}