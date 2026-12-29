
import java.util.*;

// Cre by ManhNTzz
class HocPhan implements Comparable<HocPhan> {
    private String id, name, gv;
    private int nhom;

    public HocPhan(String id, String name, int nhom, String gv) {
        this.id = id;
        this.name = name;
        this.gv = gv;
        this.nhom = nhom;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                String.format("%02d", nhom);
    }

    @Override
    public int compareTo(HocPhan o) {
        if (this.id.equals(o.id)) {
            return Integer.compare(this.nhom, o.nhom);
        }
        return this.id.compareTo(o.id);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<String, ArrayList<HocPhan>> lk = new LinkedHashMap<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            String id = sc.nextLine();
            String name = sc.nextLine();
            int nhom = Integer.parseInt(sc.nextLine());
            String gv = sc.nextLine();
            if (!lk.containsKey(gv)) {
                lk.put(gv, new ArrayList<>());
            }
            lk.get(gv).add(new HocPhan(id, name, nhom, gv));
            Collections.sort(lk.get(gv));
        }
        int q = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= q; i++) {
            String gv = sc.nextLine();
            System.out.println(String.format("Danh sach cho giang vien %s:", gv));
            for (HocPhan x : lk.get(gv)) {
                System.out.println(x);
            }
        }
    }
}