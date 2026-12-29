
import java.io.File;
import java.io.IOException;
import java.util.*;

// Cre by ManhNTzz
class LoaiPhong implements Comparable<LoaiPhong> {
    private String id, name, gia, phi;

    public LoaiPhong(String s) {
        String a[] = s.split("\\s+");
        id = a[0];
        name = a[1];
        gia = a[2];
        phi = a[3];
    }

    @Override
    public String toString() {
        return id + " " + name + " " + gia + " " + phi;
    }

    @Override
    public int compareTo(LoaiPhong o) {
        return this.name.compareTo(o.name);
    }

}

public class J07045 {
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while (n-- > 0) {
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for (LoaiPhong tmp : ds) {
            System.out.println(tmp);
        }
    }

    public static void main2021548(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while (n-- > 0) {
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for (LoaiPhong tmp : ds) {
            System.out.println(tmp);
        }
    }
}
