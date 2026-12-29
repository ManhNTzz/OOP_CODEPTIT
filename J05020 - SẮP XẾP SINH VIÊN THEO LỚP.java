
import java.util.*;

// Cre by ManhNTzz
class SinhVien implements Comparable<SinhVien> {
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
                name + " " + lop + " " + mail;
    }

    @Override
    public int compareTo(SinhVien o) {
        if (this.lop.equals(o.lop)) {
            return this.id.compareTo(o.id);
        }
        return this.lop.compareTo(o.lop);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SinhVien> arr = new ArrayList<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < t; i++) {
            arr.add(new SinhVien(
                    sc.nextLine(),
                    sc.nextLine(),
                    sc.nextLine(),
                    sc.nextLine()));
        }
        Collections.sort(arr);
        for (SinhVien x : arr) {
            System.out.println(x);
        }
    }
}