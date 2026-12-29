
import java.io.*;
import java.util.*;

// Cre by ManhNTzz
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String[] s = sc.nextLine().trim().toLowerCase().split("\n");
            for (String x : s) {
                x = x.trim().replaceAll("\\s+", " ").replaceAll("\\s+([.!?])", "$1");
                String res = "";
                res += x.substring(0, 1).toUpperCase() + x.substring(1);
                if (x.charAt(x.length() - 1) != '.' && x.charAt(x.length() - 1) != '?'
                        && x.charAt(x.length() - 1) != '!') {
                    res += ".";
                }
                System.out.println(res);
            }
        }
    }
}