import java.util.Scanner;

// Cre by ManhNTzz
class Point {

    private double x, y;

    public Point() {
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distance(Point secondPoint) {
        return Math.sqrt(Math.pow(this.x - secondPoint.x, 2) + Math.pow(this.y - secondPoint.y, 2));
    }

    public double distance(Point p1, Point p2) {
        return Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
    }

    @Override
    public String toString() {
        return super.toString(); // Generated from
                                 // nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            Point p1 = new Point(sc.nextDouble(), sc.nextDouble());
            Point p2 = new Point(sc.nextDouble(), sc.nextDouble());
            Point p3 = new Point(sc.nextDouble(), sc.nextDouble());
            if (p1.distance(p2) + p1.distance(p3) <= p2.distance(p3)) {
                System.out.println("INVALID");
            } else if (p1.distance(p2) + p2.distance(p3) <= p1.distance(p3)) {
                System.out.println("INVALID");
            } else if (p2.distance(p3) + p1.distance(p3) <= p1.distance(p2)) {
                System.out.println("INVALID");
            } else {
                double s = (double) 1 / 4
                        * Math.sqrt((p1.distance(p2) + p1.distance(p3) + p2.distance(p3))
                                * (-p1.distance(p2) + p1.distance(p3) + p2.distance(p3))
                                * (p1.distance(p2) - p1.distance(p3) + p2.distance(p3))
                                * (p1.distance(p2) + p1.distance(p3) - p2.distance(p3)));
                System.out.println(String.format("%.3f",
                        Math.PI * Math.pow(p1.distance(p2) * p1.distance(p3) * p2.distance(p3) / (4 * s), 2)));
            }
        }
    }
}
