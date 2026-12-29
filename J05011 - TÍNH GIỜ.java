
import java.util.*;

// Cre by ManhNTzz
class Time implements Comparable<Time> {
    private String id, name, vao, ra;
    private int tong;

    public int time(String s) {
        String a[] = s.split(":");
        return Integer.parseInt(a[0]) * 60 + Integer.parseInt(a[1]);
    }

    public Time(String id, String name, String vao, String ra) {
        this.id = id;
        this.name = name;
        this.vao = vao;
        this.ra = ra;
        tong = time(ra) - time(vao);
    }

    @Override
    public String toString() {
        int gio = tong / 60;
        int phut = tong % 60;
        return id + " " +
                name + " " + gio + " gio " +
                phut + " phut";

    }

    @Override
    public int compareTo(Time o) {
        return Integer.compare(o.tong, this.tong);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Time> arr = new ArrayList<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            arr.add(new Time(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        Collections.sort(arr);
        for (Time x : arr) {
            System.out.println(x);
        }
    }
}
