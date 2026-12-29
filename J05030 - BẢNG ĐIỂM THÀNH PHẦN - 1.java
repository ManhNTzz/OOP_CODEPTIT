
import java.util.*;

// Cre by ManhNTzz

class BangDiem implements Comparable<BangDiem> {
    private String id, name, lop;
    private double d1, d2, d3;

    public BangDiem(String id, String name, String lop, double d1, double d2, double d3) {
        this.id = id;
        this.name = name;
        this.lop = lop;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                lop + " " +
                String.format("%.1f", d1) + " " +
                String.format("%.1f", d2) + " " +
                String.format("%.1f", d3) + " ";
    }

    @Override
    public int compareTo(BangDiem o) {
        return this.id.compareTo(o.id);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<BangDiem> arr = new ArrayList<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            arr.add(new BangDiem(sc.nextLine(), sc.nextLine(), sc.nextLine(),
                    Double.parseDouble(sc.nextLine()),
                    Double.parseDouble(sc.nextLine()),
                    Double.parseDouble(sc.nextLine())));
        }

        Collections.sort(arr);
        int dem = 1;
        for (BangDiem x : arr) {
            System.out.print(dem + " ");
            dem++;
            System.out.println(x);
        }
    }
}