
import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

// Cre by ManhNTzz
class Phong implements Comparable<Phong> {
    private String id, name, phong, nhan, tra;
    private long dv, gia, ngay, tien;

    public String CH(String s) {
        String a[] = s.trim().split("\\s+");
        String res = "";
        for (String x : a) {
            res += x.substring(0, 1).toUpperCase() + x.substring(1).toLowerCase() + " ";
        }
        return res;
    }

    public Phong(String id, String name, String phong, String nhan, String tra, long dv) {
        this.id = id;
        this.phong = phong;
        this.name = CH(name);
        String tang = phong.substring(0, 1);
        if (tang.equals("1")) {
            gia = 25;
        } else if (tang.equals("2")) {
            gia = 34;
        } else if (tang.equals("3")) {
            gia = 50;
        } else
            gia = 80;
        this.nhan = nhan;
        this.tra = tra;
        this.dv = dv;
        LocalDate a = LocalDate.parse(nhan, DateTimeFormatter.ofPattern("d/M/yyyy"));
        LocalDate b = LocalDate.parse(tra, DateTimeFormatter.ofPattern("d/M/yyyy"));
        ngay = ChronoUnit.DAYS.between(a, b) + 1;
        tien = ngay * gia + dv;
    }

    @Override
    public String toString() {
        return id + " " + name + phong + " " + ngay + " " + tien;
    }

    @Override
    public int compareTo(Phong o) {
        return Long.compare(o.tien, this.tien);
    }

}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<Phong> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new Phong(String.format("KH%02d", i),
                    sc.nextLine(),
                    sc.nextLine().trim(),
                    sc.nextLine().trim(),
                    sc.nextLine().trim(),
                    Long.parseLong(sc.nextLine())));
        }
        Collections.sort(arr);
        for (Phong x : arr) {
            System.out.println(x);
        }
    }
}