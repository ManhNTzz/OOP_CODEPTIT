
import java.util.*;

// Cre by ManhNTzz
class Point3D {
    private int x, y, z;

    public Point3D() {
    }

    public Point3D(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public static boolean check(Point3D p1, Point3D p2, Point3D p3, Point3D p4) {
        // AB: p1 -> p2
        int abX = p2.x - p1.x;
        int abY = p2.y - p1.y;
        int abZ = p2.z - p1.z;

        // AC: p1 -> p3
        int acX = p3.x - p1.x;
        int acY = p3.y - p1.y;
        int acZ = p3.z - p1.z;

        // AD: p1 -> p4
        int adX = p4.x - p1.x;
        int adY = p4.y - p1.y;
        int adZ = p4.z - p1.z;

        // n
        int nX = abY * acZ - abZ * acY;
        int nY = abZ * acX - abX * acZ;
        int nZ = abX * acY - acX * abY;

        return nX * adX + nY * adY + nZ * adZ == 0;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            Point3D p1 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());
            Point3D p2 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());
            Point3D p3 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());
            Point3D p4 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());

            if (Point3D.check(p1, p2, p3, p4)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    public static void main1889946(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            Point3D p1 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());
            Point3D p2 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());
            Point3D p3 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());
            Point3D p4 = new Point3D(sc.nextInt(), sc.nextInt(), sc.nextInt());

            if (Point3D.check(p1, p2, p3, p4)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
