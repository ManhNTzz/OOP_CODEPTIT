
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

// Cre by ManhNTzz

class KhachSan implements Comparable<KhachSan> {
    private String id, name, sp, nhan, tra;
    private long tien, gia, dv;
    private long ngayo;

    public int time(String s) {
        String a[] = s.split("/");
        return Integer.parseInt(a[0]) + Integer.parseInt(a[1]) * 30 + Integer.parseInt(a[2]) * 365;
    }

    public KhachSan(String id, String name, String sp, String nhan, String tra, int dv) {
        this.id = id;
        this.name = name;
        this.sp = sp;
        this.nhan = nhan;
        this.tra = tra;
        this.dv = dv;
        LocalDate a = LocalDate.parse(nhan, DateTimeFormatter.ofPattern("d/M/yyyy"));
        LocalDate b = LocalDate.parse(tra, DateTimeFormatter.ofPattern("d/M/yyyy"));
        ngayo = ChronoUnit.DAYS.between(a, b) + 1;
        if (sp.charAt(0) == '1') {
            gia = 25;
        } else if (sp.charAt(0) == '2') {
            gia = 34;
        } else if (sp.charAt(0) == '3') {
            gia = 50;
        } else {
            gia = 80;
        }
        tien = gia * ngayo + dv;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " + sp + " " + ngayo + " " + tien;
    }

    @Override
    public int compareTo(KhachSan o) {
        return Long.compare(o.tien, this.tien);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<KhachSan> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new KhachSan(String.format("KH%02d", i),
                    sc.nextLine(),
                    sc.nextLine(),
                    sc.nextLine().trim(),
                    sc.nextLine().trim(),
                    Integer.parseInt(sc.nextLine().trim())));
        }
        Collections.sort(arr);
        for (KhachSan x : arr) {
            System.out.println(x);
        }
    }
}