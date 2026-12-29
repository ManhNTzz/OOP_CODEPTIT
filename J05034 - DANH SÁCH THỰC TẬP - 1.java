
import java.util.*;

// Cre by ManhNTzz
class Intern implements Comparable<Intern> {
    private String stt, id, name, lop, mail, dn;

    public Intern(String stt, String id, String name, String lop, String mail, String dn) {
        this.stt = stt;
        this.id = id;
        this.name = name;
        this.lop = lop;
        this.mail = mail;
        this.dn = dn;
    }

    public String getDn() {
        return dn;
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
    public int compareTo(Intern o) {
        return this.name.compareTo(o.name);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<Intern> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new Intern(i + "",
                    sc.nextLine(),
                    sc.nextLine(),
                    sc.nextLine(),
                    sc.nextLine(),
                    sc.nextLine()));
        }
        Collections.sort(arr);
        int q = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= q; i++) {
            String key = sc.nextLine();
            for (Intern x : arr) {
                if (x.getDn().equals(key)) {
                    System.out.println(x);
                }
            }
        }
    }
}