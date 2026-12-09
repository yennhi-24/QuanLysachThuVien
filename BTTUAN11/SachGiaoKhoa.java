import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
   private String tinhTrang;

   public SachGiaoKhoa() {
   }

   public SachGiaoKhoa(String var1, String var2, int var3, double var5, String var6) {
      super(var1, var2, var3, var5, 0.0);
      this.tinhTrang = var6;
      this.tinhThanhTien();
   }

   public void nhap(Scanner var1) {
      super.nhap(var1);
      System.out.print("Nhap tinh trang (moi/cu): ");
      this.tinhTrang = var1.nextLine();
      this.tinhThanhTien();
   }

   public double tinhThanhTien() {
      if ("moi".equalsIgnoreCase(this.tinhTrang)) {
         this.thanhTien = (double)this.soLuong * this.donGia;
      } else {
         this.thanhTien = (double)this.soLuong * this.donGia * (double)0.5F;
      }
      return thanhTien;
   }

   public String toString() {
      String var10000 = super.toString();
      return "[SGK] " + var10000 + ", Tinh trang: " + this.tinhTrang;
   }
}
