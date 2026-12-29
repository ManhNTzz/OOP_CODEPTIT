
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.*;

// Cre by ManhNTzz
public class J07029 {
    public static boolean isPrime(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return n > 1;
    }

    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<Integer> arr = (ArrayList<Integer>) ois.readObject();
        TreeMap<Integer, Integer> tree = new TreeMap<>(Comparator.reverseOrder());
        for (Integer x : arr) {
            if (isPrime(x))
                tree.put(x, tree.getOrDefault(x, 0) + 1);
        }
        int i = 0;
        for (Integer x : tree.keySet()) {
            if (i == 10)
                break;
            System.out.println(x + " " + tree.get(x));
            i++;
        }
    }
}