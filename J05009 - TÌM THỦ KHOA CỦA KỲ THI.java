import java.util.*;

// Cre by ManhNTzz
class ThiSinh implements Comparable<ThiSinh> {
    private String id, name, dob;
    private double d1, d2, d3, tong;

    public ThiSinh(String id, String name, String dob, double d1, double d2, double d3) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
        tong = d1 + d2 + d3;
    }

    public double getTong() {
        return tong;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                dob + " " +
                String.format("%.1f", tong);
    }

    @Override
    public int compareTo(ThiSinh o) {
        return Double.compare(o.tong, this.tong);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<ThiSinh> arr = new ArrayList<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            arr.add(new ThiSinh(i + "", sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()),
                    Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine())));
        }
        Collections.sort(arr);
        System.out.println(arr.get(0));
        for (int i = 1; i < t; i++) {
            if (arr.get(i).getTong() == arr.get(i - 1).getTong()) {
                System.out.println(arr.get(i));
            }
        }
    }
}