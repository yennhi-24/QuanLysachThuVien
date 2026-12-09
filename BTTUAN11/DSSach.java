import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public void themSach(Sach s) {
        s.tinhThanhTien();
        ds.add(s);
    }
    public void themSachThamKhao(String maSach, String tenSach, int soLuong, double donGia, double thue) {
        SachThamKhao stk = new SachThamKhao(maSach, tenSach, donGia, soLuong, thue);
        stk.tinhThanhTien();
        ds.add(stk);
}

//  Tạo và thêm SachGiaoKhoa mới từ thông tin cơ bản của sách và tinhTrang
    public void themSachGiaoKhoa(String maSach, String tenSach, int soLuong, double donGia, String tinhTrang) {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, tenSach, soLuong, donGia, tinhTrang);
        sgk.tinhThanhTien();
        ds.add(sgk);
}

//  Tính tổng tiền của tất cả các cuốn sách trong thư viện
    public double tinhTongTienTatCaSach() {
        double tongTien = 0;
        for (Sach s : ds) {
            s.tinhThanhTien();
            tongTien += s.getThanhTien();
        }
        return tongTien;
}
    public boolean xoaTheoMa(String maSach) {
        return ds.removeIf(s -> s.getMaSach().equalsIgnoreCase(maSach));
    }

    public boolean capNhatTheoMa(String maSach, Scanner sc) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                System.out.print("Nhap ten sach moi: ");
                s.setTenSach(sc.nextLine());
                System.out.print("Nhap don gia moi: ");
                s.setDonGia(Double.parseDouble(sc.nextLine()));
                System.out.print("Nhap so luong moi: ");
                s.setSoLuong(Integer.parseInt(sc.nextLine()));
                s.tinhThanhTien();
                return true;
            }
        }
        return false;
    }

    public void thongKeTheoLoai() {
        int countSGK = 0;
        int countSTK = 0;
        double tongTienSGK = 0;
        double tongTienSTK = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                countSGK++;
                tongTienSGK += s.getThanhTien();
            } else if (s instanceof SachThamKhao) {
                countSTK++;
                tongTienSTK += s.getThanhTien();
            }
        }

        System.out.println("=== THONG KE THEO LOAI SACH ===");
        System.out.println("Sach giao khoa: " + countSGK + " cuon | Tong tien: " + tongTienSGK);
        System.out.println("Sach tham khao: " + countSTK + " cuon | Tong tien: " + tongTienSTK);
    }

    public void hienThiDanhSach() {
        for (Sach s : ds) {
            System.out.println(s);
        }
    }
}
