package BTTUAN9;
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public void nhap(Scanner scanner) {
        super.nhap(scanner);
        System.out.print("NHAP TIEN THUE: ");
        thue = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        return (soLuong * donGia) + thue;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" THUE: %-10.2f , THANH TIEN: %.2f\n", thue, tinhThanhTien());
    }
}
