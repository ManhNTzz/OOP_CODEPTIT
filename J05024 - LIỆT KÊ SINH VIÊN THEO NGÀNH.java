
import java.util.*;

// Cre by ManhNTzz
class SinhVien {
    private String id, name, lop, mail;

    public SinhVien(String id, String name, String lop, String mail) {
        this.id = id;
        this.name = name;
        this.lop = lop;
        this.mail = mail;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                lop + " " + mail;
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
            String key = "";
            if (id.contains("DCKT")) {
                key = "KE TOAN";
            } else if (id.contains("DCCN") && !lop.startsWith("E")) {
                key = "CONG NGHE THONG TIN";
            } else if (id.contains("DCAT") && !lop.startsWith("E")) {
                key = "AN TOAN THONG TIN";
            } else if (id.contains("DCVT")) {
                key = "VIEN THONG";
            } else if (id.contains("DCDT")) {
                key = "DIEN TU";
            }
            if (!lk.containsKey(key)) {
                lk.put(key, new ArrayList<>());
            }
            lk.get(key).add(new SinhVien(id, name, lop, mail));
        }
        int q = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= q; i++) {
            String nganh = sc.nextLine().toUpperCase();
            System.out.println(String.format("DANH SACH SINH VIEN NGANH %s:", nganh));
            for (SinhVien x : lk.get(nganh)) {
                System.out.println(x);
            }
        }
        sc.close();
    }
}
