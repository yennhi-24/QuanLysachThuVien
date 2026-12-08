import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();
        int chon;
        do {
            System.out.println("\n===== QUAN LY SACH THU VIEN =====");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Xoa sach theo ma");
            System.out.println("4. Cap nhat sach theo ma");
            System.out.println("5. Thong ke theo loai sach");
            System.out.println("6. Hien thi danh sach");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    SachGiaoKhoa sgk = new SachGiaoKhoa();
                    sgk.nhap(sc);
                    dsSach.themSach(sgk);
                    System.out.println("Da them sach giao khoa.");
                    break;
                case 2:
                    SachThamKhao stk = new SachThamKhao();
                    stk.nhap(sc);
                    dsSach.themSach(stk);
                    System.out.println("Da them sach tham khao.");
                    break;
                case 3:
                    System.out.print("Nhap ma sach can xoa: ");
                    String maXoa = sc.nextLine();
                    if (dsSach.xoaTheoMa(maXoa)) {
                        System.out.println("Da xoa sach.");
                    } else {
                        System.out.println("Khong tim thay ma sach.");
                    }
                    break;
                case 4:
                    System.out.print("Nhap ma sach can cap nhat: ");
                    String maSua = sc.nextLine();
                    if (dsSach.capNhatTheoMa(maSua, sc)) {
                        System.out.println("Da cap nhat.");
                    } else {
                        System.out.println("Khong tim thay ma sach.");
                    }
                    break;
                case 5:
                    dsSach.thongKeTheoLoai();
                    break;
                case 6:
                    dsSach.hienThiDanhSach();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 0);
    }
}
