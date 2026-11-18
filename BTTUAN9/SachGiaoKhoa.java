package BTTUAN9;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; 

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhap(Scanner scanner) {
        super.nhap(scanner);
        System.out.print("NHAP TINH TRANG SACH (MOI/CU): ");
        tinhTrang = scanner.nextLine().trim().toLowerCase();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equals("mới")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf("TINH TRANG: %-8s ,THANH TIEN: %.2f\n", tinhTrang, tinhThanhTien());
    }
}
