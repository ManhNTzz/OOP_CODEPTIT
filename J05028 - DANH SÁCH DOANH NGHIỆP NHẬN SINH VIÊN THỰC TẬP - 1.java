
import java.util.*;

// Cre by ManhNTzz
class DoanhNghiep implements Comparable<DoanhNghiep> {
    private String id, name;
    private int quantity;

    public DoanhNghiep(String id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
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
        ArrayList<DoanhNghiep> arr = new ArrayList<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            arr.add(new DoanhNghiep(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine())));
        }

        Collections.sort(arr);
        for (DoanhNghiep x : arr) {
            System.out.println(x);
        }
    }
}