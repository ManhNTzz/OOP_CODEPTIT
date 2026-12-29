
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
                lop + " " +
                mail;
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        LinkedHashMap<String, ArrayList<SinhVien>> link = new LinkedHashMap<>();
        for (int i = 1; i <= t; i++) {
            String id = sc.nextLine();
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String mail = sc.nextLine();

            if (!link.containsKey("20" + lop.substring(1, 3))) {
                link.put("20" + lop.substring(1, 3), new ArrayList<>());
            }

            link.get("20" + lop.substring(1, 3)).add(new SinhVien(id, name, lop, mail));
        }
        int q = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= q; i++) {
            String lop = sc.nextLine();
            System.out.println(String.format("DANH SACH SINH VIEN KHOA %s:", lop));
            for (SinhVien x : link.get(lop)) {
                System.out.println(x);
            }
        }
    }
}
