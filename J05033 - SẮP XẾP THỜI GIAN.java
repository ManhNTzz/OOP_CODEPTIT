
import java.util.*;

// Cre by ManhNTzz
class Time implements Comparable<Time> {
    private int gio, phut, giay;

    public Time() {
    }

    public Time(int gio, int phut, int giay) {
        this.gio = gio;
        this.phut = phut;
        this.giay = giay;
    }

    @Override
    public int compareTo(Time o) {
        if (this.gio == o.gio) {
            if (this.phut == o.phut) {
                return this.giay - o.giay;
            }
            return this.phut - o.phut;
        }
        return this.gio - o.gio;
    }

    @Override
    public String toString() {
        return gio + " " + phut + " " + giay;
    }

}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Time> arr = new ArrayList<>();
        int n = sc.nextInt();
        while (n-- > 0) {
            arr.add(new Time(sc.nextInt(), sc.nextInt(), sc.nextInt()));
        }
        Collections.sort(arr);

        for (Time t : arr) {
            System.out.println(t);
        }
    }
}
