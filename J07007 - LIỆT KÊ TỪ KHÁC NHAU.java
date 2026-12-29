
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

// Cre by ManhNTzz
public class J07007 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        TreeSet<String> tree = new TreeSet<>();
        while (sc.hasNext()) {
            tree.add(sc.next().toLowerCase());
        }
        for (String x : tree) {
            System.out.println(x);
        }
    }
}