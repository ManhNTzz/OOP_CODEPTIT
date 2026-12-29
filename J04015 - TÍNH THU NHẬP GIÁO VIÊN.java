
import java.util.*;

// Cre by ManhNTzz
class GiaoVien {
    private String id, name;
    private int lcb, bac, pc, tn;

    public GiaoVien(String id, String name, int lcb) {
        this.id = id;
        this.name = name;
        this.lcb = lcb;
        if (id.substring(0, 2).equals("HT")) {
            pc = 2000000;
        } else if (id.substring(0, 2).equals("HP")) {
            pc = 900000;
        } else {
            pc = 500000;
        }
        bac = Integer.parseInt(id.substring(2));
        tn = lcb * bac + pc;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                bac + " " + pc + " " + tn;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GiaoVien a = new GiaoVien(sc.nextLine(), sc.nextLine(), sc.nextInt());
        System.out.println(a);
    }
}