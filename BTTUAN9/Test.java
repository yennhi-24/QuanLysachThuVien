package BTTUAN9;
import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        System.out.print("NHAP SO LUONG SACH GIAO KHOA CAN THEM: ");
        int nSGK = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < nSGK; i++) {
            System.out.println("NHAP THONG TIN SGK THU " + (i + 1));
            SachGiaoKhoa sgk = new SachGiaoKhoa();
            sgk.nhap(scanner);
            danhSachSach.add(sgk);
        }

        System.out.print("\nNHAP SO LUONG SACH CAN THEM: ");
        int nSTK = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < nSTK; i++) {
            System.out.println("NHAP THONG TN SACH THAM KHAO THU" + (i + 1) + " ---");
            SachThamKhao stk = new SachThamKhao();
            stk.nhap(scanner);
            danhSachSach.add(stk);
        }

        System.out.println("\n DANH SÁCH THƯ VIỆN");
        for (Sach s : danhSachSach) {
            s.xuat();
        }

        double tongTienSGK = 0;
        double tongTienSTK = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa) {
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongTienSTK += s.tinhThanhTien();
            }
        }
        System.out.println("\nTHANH TIEN");
        System.out.printf("TONG TIEN SGK: %.2f\n", tongTienSGK);
        System.out.printf("TONG TIEN STK: %.2f\n", tongTienSTK);

        double tongDonGiaSTK = 0;
        int demSTK = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachThamKhao) {
                tongDonGiaSTK += s.getDonGia();
                demSTK++;
            }
        }
        if (demSTK > 0) {
            System.out.printf("TRUNG BINH DON GIA STK: %.2f\n", (tongDonGiaSTK / demSTK));
        } else {
            System.out.println("KHONG CO SACH THAM KHAO");
        }
        System.out.print("NHAP TEN NHA XUAT BAN SGK: ");
        String nxbX = scanner.nextLine().trim();
        System.out.println("DANH SACH SGK CỦA NHA XUAT BAN '" + nxbX + "':");
        boolean found = false;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbX)) {
                s.xuat();
                found = true;
            }
        }
        if (!found) {
            System.out.println("KHONG TIM THAY SGK.");
        }
        
        scanner.close();
    }
}
