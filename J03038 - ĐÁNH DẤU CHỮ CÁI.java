
import java.util.Scanner;
import java.util.HashSet;

// Cre by ManhNTzz
// Dùng HashSet thay TreeSet vì
// Vì đề bài chỉ yêu cầu đếm số lượng ký tự khác nhau (không cần hiển thị danh sách hay sắp xếp theo thứ tự từ điển)

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        HashSet<Character> set = new HashSet<>();
        for (char c : s.toCharArray()) {
            set.add(c);
        }
        System.out.println(set.size());
        sc.close();
    }
}
