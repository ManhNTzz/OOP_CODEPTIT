
import java.util.*;

// Cre by ManhNTzz
class DoanhNghiep implements Comparable<DoanhNghiep> {
    private String id, name;
    private int quantity;

    public DoanhNghiep() {
    }

    public DoanhNghiep(String id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                quantity;
    }

    @Override
    public int compareTo(DoanhNghiep o) {
        if (this.quantity == o.quantity) {
            return this.id.compareTo(o.id);
        }
        return Integer.compare(o.quantity, this.quantity);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<DoanhNghiep> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new DoanhNghiep(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine())));
        }

        Collections.sort(arr);

        int q = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= q; i++) {

            int a = sc.nextInt(), b = sc.nextInt();
            System.out.println(String.format("DANH SACH DOANH NGHIEP NHAN TU %d DEN %d SINH VIEN:", a, b));
            for (DoanhNghiep x : arr) {
                if (x.getQuantity() >= a && x.getQuantity() <= b) {
                    System.out.println(x);
                }
            }
        }
    }
}
