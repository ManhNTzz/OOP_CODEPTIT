
import java.util.HashMap;
import java.util.Scanner;

// Cre by ManhNTzz
// Sử dụng HashMap để kiểm tra số lần xuất hiện mail giống nhau

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        HashMap<String, Integer> map = new HashMap<>();
        while (t-- > 0) {
            String[] a = sc.nextLine().toLowerCase().trim().split("\\s+");
            String res = a[a.length - 1];
            for (int i = 0; i < a.length - 1; i++) {
                res += a[i].charAt(0);
            }
            if (!map.containsKey(res)) {
                map.put(res, 1);
                System.out.println(res + "@ptit.edu.vn");
            } else {
                map.put(res, map.get(res) + 1);
                System.out.println(res + map.get(res) + "@ptit.edu.vn");
            }
        }
        sc.close();
    }
}