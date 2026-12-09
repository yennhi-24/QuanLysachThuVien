import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong, double thue) {
        super(maSach, tenSach,soLuong, donGia,0);
        this.thue = thue;
        tinhThanhTien();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap thue: ");
        thue = Double.parseDouble(sc.nextLine());
        tinhThanhTien();
    }

    @Override
    public void tinhThanhTien() {
        thanhTien = soLuong * donGia + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + ", Thue: " + thue;
    }
}
