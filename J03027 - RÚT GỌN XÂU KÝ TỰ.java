
import java.util.Scanner;
import java.util.Stack;

// Cre by ManhNTzz

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if (st.isEmpty() || st.peek() != c) {
                st.push(c);
            } else {
                if (st.peek() == c) {
                    st.pop();
                }
            }
        }
        if (st.isEmpty()) {
            System.out.println("Empty String");
        } else {
            for (char c : st) {
                System.out.print(c);
            }
        }
        sc.close();
    }
}