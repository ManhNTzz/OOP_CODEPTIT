
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

// Cre by ManhNTzz

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            Set<String> set = new HashSet<>();
            String[] s1 = sc.nextLine().trim().split("\\s+");
            String s2 = sc.nextLine();
            for (String x : s1) {
                if (!s2.contains(x)) {
                    set.add(x);
                }
            }
            for (String x : set) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}