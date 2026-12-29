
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
                name + " " +
                lop + " " +
                mail;
    }

    @Override
    public int compareTo(SinhVien o) {
        return this.id.compareTo(o.id);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SinhVien> arr = new ArrayList<>();
        while (sc.hasNextLine()) {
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
