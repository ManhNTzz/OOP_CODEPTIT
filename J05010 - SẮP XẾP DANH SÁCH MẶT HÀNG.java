import java.util.*;

// Cre by ManhNTzz
class MatHang implements Comparable<MatHang> {
    private String id, name, group;
    private double profit;

    public MatHang(String id, String name, String group, double a, double b) {
        this.id = id;
        this.name = name;
        this.group = group;
        this.profit = b - a;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                group + " " +
                String.format("%.2f", profit);
    }

    @Override
    public int compareTo(MatHang o) {
        return Double.compare(o.profit, this.profit);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<MatHang> arr = new ArrayList<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            arr.add(new MatHang(i + "", sc.nextLine(), sc.nextLine(),
                    Double.parseDouble(sc.nextLine()),
                    Double.parseDouble(sc.nextLine())));
        }

        Collections.sort(arr);
        for (MatHang x : arr) {
            System.out.println(x);
        }
    }
}