
import java.util.Scanner;

// Cre by ManhNTzz
public class Main {

    public static class NhanVien {

        private String manv, hoten, gt, ngaysinh, diachi, mathue, ngayki;

        public NhanVien(String hoten, String gt, String ngaysinh, String diachi, String mathue, String ngayki) {
            this.manv = "00001";
            this.hoten = hoten;
            this.gt = gt;
            this.ngaysinh = ngaysinh;
            this.diachi = diachi;
            this.mathue = mathue;
            this.ngayki = ngayki;
        }

        public String toString() {
            return manv + " " + hoten + " " + gt + " " + ngaysinh + " " + diachi + " " + mathue + " " + ngayki;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NhanVien a = new NhanVien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(),
                sc.nextLine());
        System.out.println(a);
    }
}
