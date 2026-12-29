
import java.util.*;

// Cre by ManhNTzz
class ThiSinh {
    private String name, dob;
    private double d1, d2, d3;

    public ThiSinh(String name, String dob, double d1, double d2, double d3) {
        this.name = name;
        this.dob = dob;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }

    @Override
    public String toString() {
        return name + " " +
                dob + " " +
                String.format("%.1f", d1 + d2 + d3);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ThiSinh a = new ThiSinh(sc.nextLine(), sc.next(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.println(a);
    }
}
