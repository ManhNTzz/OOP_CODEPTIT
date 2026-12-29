
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.*;

// Cre by ManhNTzz
public class J07030 {
    public static boolean isPrime(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream ois1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ArrayList<Integer> arr1 = (ArrayList<Integer>) ois1.readObject();
        ObjectInputStream ois2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));
        ArrayList<Integer> arr2 = (ArrayList<Integer>) ois2.readObject();
        TreeMap<Integer, Integer> tree = new TreeMap<>();
        for (Integer x : arr1) {
            if (isPrime(x)) {
                if (isPrime(1000000 - x) && x < 1000000 - x && arr1.contains(1000000 - x) && !arr2.contains(x)
                        && !arr2.contains(1000000 - x)) {
                    tree.put(x, 1000000 - x);
                }
            }
        }
        for (Integer x : tree.keySet()) {
            System.out.println(x + " " + tree.get(x));
        }

    }
}