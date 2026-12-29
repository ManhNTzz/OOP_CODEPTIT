
import java.util.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
// Cre by ManhNTzz
class Tuoi implements Comparable<Tuoi> {
    private String name;
    private LocalDate dob;

    public Tuoi(String name, String dob) {
        this.name = name;
        this.dob = LocalDate.parse(dob, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    @Override
    public int compareTo(Tuoi o) {
        return this.dob.compareTo(o.dob);
    }

    @Override
    public String toString() {
        return name;
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<Tuoi> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new Tuoi(sc.next(), sc.next()));
        }

        Collections.sort(arr);
        System.out.println(arr.get(t - 1));
        System.out.println(arr.get(0));
    }
}
