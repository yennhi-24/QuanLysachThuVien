import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach,soLuong, donGia,0);
        this.tinhTrang = tinhTrang;
        tinhThanhTien();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tinh trang (moi/cu): ");
        tinhTrang = sc.nextLine();
        tinhThanhTien();
    }

    @Override
    public void tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            thanhTien = soLuong * donGia;
        } else {
            thanhTien = soLuong * donGia * 0.5;
        }
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() + ", Tinh trang: " + tinhTrang;
    }
}
