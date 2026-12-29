
import java.util.*;

// Cre by ManhNTzz
class IntSet {
    private TreeSet<Integer> set;

    public IntSet(int[] a) {
        set = new TreeSet<>();
        for (int e : a) {
            set.add(e);
        }
    }

    public IntSet(TreeSet<Integer> set) {
        this.set = set;
    }

    public IntSet union(IntSet o) {
        TreeSet<Integer> res = new TreeSet<>();
        res.addAll(this.set);
        res.addAll(o.set);
        return new IntSet(res);
    }

    @Override
    public String toString() {
        String res = "";
        for (int e : set) {
            res += e + " ";
        }
        return res;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();
        for (int i = 0; i < m; i++)
            b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.union(s2);
        System.out.println(s3);
    }

    public static void main2134642(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();
        for (int i = 0; i < m; i++)
            b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.union(s2);
        System.out.println(s3);
    }
}
