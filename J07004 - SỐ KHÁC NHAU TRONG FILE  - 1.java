
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

// Cre by ManhNTzz
public class J07004 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        TreeMap<Integer, Integer> map = new TreeMap<>();
        while (sc.hasNext()) {
            int a = Integer.parseInt(sc.next());
            map.put(a, map.getOrDefault(a, 0) + 1);
        }
        for (Integer x : map.keySet()) {
            System.out.println(x + " " + map.get(x));
        }
        sc.close();
    }
}