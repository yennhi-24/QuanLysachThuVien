import java.util.Scanner;
public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      DSSach var2 = new DSSach();

      int var3;
      do {
         System.out.println("\n===== QUAN LY SACH THU VIEN =====");
         System.out.println("1. Them sach giao khoa");
         System.out.println("2. Them sach tham khao");
         System.out.println("3. Xoa sach theo ma");
         System.out.println("4. Cap nhat sach theo ma");
         System.out.println("5. Thong ke theo loai sach");
         System.out.println("6. Hien thi danh sach");
         System.out.println("7. Nhap thong tin tao & them sach tham khao");
         System.out.println("8. Nhap thong tin tao & them sach giao khoa");
         System.out.println("9. Tinh tong tien tat ca sach");
         System.out.println("0. Thoat");
         System.out.print("Chon chuc nang: ");
         var3 = Integer.parseInt(var1.nextLine());
         switch (var3) {
            case 0:
               System.out.println("Thoat chuong trinh.");
               break;
            case 1:
               SachGiaoKhoa var4 = new SachGiaoKhoa();
               var4.nhap(var1);
               var2.themSach(var4);
               System.out.println("Da them sach giao khoa.");
               break;
            case 2:
               SachThamKhao var5 = new SachThamKhao();
               var5.nhap(var1);
               var2.themSach(var5);
               System.out.println("Da them sach tham khao.");
               break;
            case 3:
               System.out.print("Nhap ma sach can xoa: ");
               String var6 = var1.nextLine();
               if (var2.xoaTheoMa(var6)) {
                  System.out.println("Da xoa sach.");
               } else {
                  System.out.println("Khong tim thay ma sach.");
               }
               break;
            case 4:
               System.out.print("Nhap ma sach can cap nhat: ");
               String var7 = var1.nextLine();
               if (var2.capNhatTheoMa(var7, var1)) {
                  System.out.println("Da cap nhat.");
               } else {
                  System.out.println("Khong tim thay ma sach.");
               }
               break;
            case 5:
               var2.thongKeTheoLoai();
               break;
            case 6:
               var2.hienThiDanhSach();
               break;
            case 7:
               System.out.print("Nhap ma sach tham khao: ");
               String maSTK = var1.nextLine();
               System.out.print("Nhap ten sach tham khao: ");
               String tenSTK = var1.nextLine();
               System.out.print("Nhap so luong: ");
               int slSTK = Integer.parseInt(var1.nextLine());
               System.out.print("Nhap don gia: ");
               double giaSTK = Double.parseDouble(var1.nextLine());
               System.out.print("Nhap thue: ");
               double thue = Double.parseDouble(var1.nextLine());
               var2.themSachThamKhao(maSTK, tenSTK, slSTK, giaSTK, thue);
               System.out.println("Da tao va them sach tham khao.");
               break;
            case 8:
               System.out.print("Nhap ma sach giao khoa: ");
               String maSGK = var1.nextLine();
               System.out.print("Nhap ten sach giao khoa: ");
               String tenSGK = var1.nextLine();
               System.out.print("Nhap so luong: ");
               int slSGK = Integer.parseInt(var1.nextLine());
               System.out.print("Nhap don gia: ");
               double giaSGK = Double.parseDouble(var1.nextLine());
               System.out.print("Nhap tinh trang (moi/cu): ");
               String tinhTrang = var1.nextLine();
               var2.themSachGiaoKhoa(maSGK, tenSGK, slSGK, giaSGK, tinhTrang);
               System.out.println("Da tao va them sach giao khoa.");
               break;
            case 9:
               System.out.println("Tong tien tat ca sach trong thu vien: " + var2.tinhTongTienTatCaSach());
               break;
            default:
               System.out.println("Lua chon khong hop le.");
         }
      } while (var3 != 0);

   }
}