
import java.util.*;

// Cre by ManhNTzz
class SinhVien implements Comparable<SinhVien> {
    private int stt;
    private String id, name, lop, mail, dn;

    public SinhVien(int stt, String id, String name, String lop, String mail, String dn) {
        this.stt = stt;
        this.id = id;
        this.name = name;
        this.lop = lop;
        this.mail = mail;
        this.dn = dn;
    }

    @Override
    public String toString() {
        return stt + " " +
                id + " " +
                name + " " +
                lop + " " +
                mail + " " +
                dn;
    }

    @Override
    public int compareTo(SinhVien o) {
        return this.id.compareTo(o.id);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<String, ArrayList<SinhVien>> lk = new LinkedHashMap<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            String id = sc.nextLine();
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String mail = sc.nextLine();
            String dn = sc.nextLine();
            if (!lk.containsKey(dn)) {
                lk.put(dn, new ArrayList<>());
            }
            lk.get(dn).add(new SinhVien(i, id, name, lop, mail, dn));
            Collections.sort(lk.get(dn));
        }
        int q = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= q; i++) {
            String dn = sc.nextLine();
            for (SinhVien x : lk.get(dn)) {
                System.out.println(x);
            }
        }
    }
}
