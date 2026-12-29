
import java.util.*;

// Cre by ManhNTzz
class Point {
    private double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point o) {
        return Math.sqrt(Math.pow(this.x - o.x, 2) + Math.pow(this.y - o.y, 2));
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            Point a = new Point(sc.nextFloat(), sc.nextFloat());
            Point b = new Point(sc.nextFloat(), sc.nextFloat());
            System.out.println(String.format("%.4f", a.distance(b)));
        }
    }
}
