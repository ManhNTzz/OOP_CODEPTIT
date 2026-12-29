import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
// Cre by ManhNTzz
class KhachHang {
    private String ma, ten, gioiTinh, ngaySinh, diaChi;

    public KhachHang(String ma, String ten, String gioiTinh, String ngaySinh, String diaChi) {
        this.ma = ma;
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getDiaChi() {
        return diaChi;
    }
}

class MatHang {
    private String ma, ten, donVi;
    private long giaMua, giaBan;

    public MatHang(String ma, String ten, String donVi, long giaMua, long giaBan) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getDonVi() {
        return donVi;
    }

    public long getGiaMua() {
        return giaMua;
    }

    public long getGiaBan() {
        return giaBan;
    }
}

class HoaDon {
    private String ma;
    private KhachHang kh;
    private MatHang mh;
    private long soLuong;

    public HoaDon(String ma, KhachHang kh, MatHang mh, long soLuong) {
        this.ma = ma;
        this.kh = kh;
        this.mh = mh;
        this.soLuong = soLuong;
    }

    @Override
    public String toString() {
        long thanhTien = mh.getGiaBan() * soLuong;
        return ma + " " + kh.getTen() + " " + kh.getDiaChi() + " "
                + mh.getTen() + " " + mh.getDonVi() + " "
                + mh.getGiaMua() + " " + mh.getGiaBan() + " "
                + soLuong + " " + thanhTien;
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scKH = new Scanner(new File("KH.in"));
        int n = Integer.parseInt(scKH.nextLine().trim());
        HashMap<String, KhachHang> khMap = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            String ma = String.format("KH%03d", i);
            String ten = scKH.nextLine().trim();
            String gioiTinh = scKH.nextLine().trim();
            String ngaySinh = scKH.nextLine().trim();
            String diaChi = scKH.nextLine().trim();
            khMap.put(ma, new KhachHang(ma, ten, gioiTinh, ngaySinh, diaChi));
        }
        scKH.close();

        Scanner scMH = new Scanner(new File("MH.in"));
        int m = Integer.parseInt(scMH.nextLine().trim());
        HashMap<String, MatHang> mhMap = new HashMap<>();
        for (int i = 1; i <= m; i++) {
            String ma = String.format("MH%03d", i);
            String ten = scMH.nextLine().trim();
            String donVi = scMH.nextLine().trim();
            long giaMua = Long.parseLong(scMH.nextLine().trim());
            long giaBan = Long.parseLong(scMH.nextLine().trim());
            mhMap.put(ma, new MatHang(ma, ten, donVi, giaMua, giaBan));
        }
        scMH.close();

        Scanner scHD = new Scanner(new File("HD.in"));
        int k = Integer.parseInt(scHD.nextLine().trim());
        ArrayList<HoaDon> dsHD = new ArrayList<>();
        for (int i = 1; i <= k; i++) {
            String maHD = String.format("HD%03d", i);
            String[] a = scHD.nextLine().trim().split("\\s+");
            KhachHang kh = khMap.get(a[0]);
            MatHang mh = mhMap.get(a[1]);
            long soLuong = Long.parseLong(a[2]);
            dsHD.add(new HoaDon(maHD, kh, mh, soLuong));
        }
        scHD.close();

        for (HoaDon hd : dsHD) {
            System.out.println(hd);
        }
    }
}