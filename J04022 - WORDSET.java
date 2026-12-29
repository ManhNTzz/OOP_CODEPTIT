
import java.util.*;

// Cre by ManhNTzz
class WordSet {

    private TreeSet<String> set;

    public WordSet(String s) {
        this.set = new TreeSet<>();
        String[] a = s.trim().toLowerCase().split("\\s+");
        for (String x : a) {
            set.add(x);
        }
    }

    public WordSet(TreeSet set) {
        this.set = set;
    }

    public WordSet union(WordSet o) {
        TreeSet res = new TreeSet<>();
        res.addAll(this.set);
        res.addAll(o.set);
        return new WordSet(res);
    }

    public WordSet intersection(WordSet o) {
        TreeSet res = new TreeSet<>();
        for (String e : set) {
            if (o.set.contains(e)) {
                res.add(e);
            }
        }
        return new WordSet(res);
    }

    @Override
    public String toString() {
        String res = "";
        for (String x : set) {
            res += x + " ";
        }
        return res;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }

    public static void main931944(String[] args) {
        Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}
