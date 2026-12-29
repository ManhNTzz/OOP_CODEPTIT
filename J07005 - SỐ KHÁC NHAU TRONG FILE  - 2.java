
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

// Cre by ManhNTzz
public class Main {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream("DATA.IN"));
        TreeMap<Integer, Integer> map = new TreeMap<>();
        while (dis.available() > 0) {
            int n = dis.readInt();
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        for (Integer x : map.keySet()) {
            System.out.println(x + " " + map.get(x));
        }
    }
}