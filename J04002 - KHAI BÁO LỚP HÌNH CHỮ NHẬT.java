import java.util.Scanner;
import java.math.BigInteger;

// Cre by ManhNTzz
class Triangle {
    private double w, h;
    private String c;

    public Triangle(double w, double h, String c) {
        this.w = w;
        this.h = h;
        this.c = c;
    }

    public double CV() {
        return (w + h) * 2;
    }

    public double S() {
        return w * h;
    }

    @Override
    public String toString() {
        return (int) CV() + " " +
                (int) S() + " " + c.substring(0, 1).toUpperCase() + c.substring(1).toLowerCase();
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        String c = sc.next();
        if (a <= 0 || b <= 0) {
            System.out.println("INVALID");
        } else {
            Triangle triangle = new Triangle(a, b, c);
            System.out.println(triangle);
        }
    }
}
