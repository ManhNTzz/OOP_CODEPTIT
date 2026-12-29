
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

// Cre by ManhNTzz
class MonHoc implements Comparable<MonHoc> {
    private String id, name, tc;

    public MonHoc(String id, String name, String tc) {
        this.id = id;
        this.name = name;
        this.tc = tc;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " + tc;
    }

    @Override
    public int compareTo(MonHoc o) {
        return this.name.compareTo(o.name);
    }

}

public class J07034 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<MonHoc> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new MonHoc(
                    sc.nextLine(),
                    sc.nextLine(),
                    sc.nextLine()));
        }
        Collections.sort(arr);
        for (MonHoc x : arr) {
            System.out.println(x);
        }
    }
}