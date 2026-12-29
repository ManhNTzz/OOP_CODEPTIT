
import java.util.Scanner;

// Cre by ManhNTzz
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String[] a = sc.nextLine().trim().split("\\s+");
            for (String c : a) {
                System.out.print(new StringBuilder(c).reverse().toString() + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
