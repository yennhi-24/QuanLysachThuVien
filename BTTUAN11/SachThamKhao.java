import java.util.Scanner;

public class SachThamKhao extends Sach {
   private double thue;

   public SachThamKhao() {
   }

   public SachThamKhao(String var1, String var2, double var3, int var5, double var6) {
      super(var1, var2, var5, var3, (double)0.0F);
      this.thue = var6;
      this.tinhThanhTien();
   }

   public void nhap(Scanner var1) {
      super.nhap(var1);
      System.out.print("Nhap thue: ");
      this.thue = Double.parseDouble(var1.nextLine());
      this.tinhThanhTien();
   }

   public double tinhThanhTien() {
      this.thanhTien = (double)this.soLuong * this.donGia + this.thue;
      return thanhTien;
   }

   public String toString() {
      String var10000 = super.toString();
      return "[STK] " + var10000 + ", Thue: " + this.thue;
   }
}

