import java.util.Scanner;
public abstract class Sach implements IThanhTien {
    protected String maSach;
    protected String tenSach;
    protected int soLuong;
    protected double donGia;
    protected double thanhTien;

    public Sach(){}

    public Sach(String maSach, String tenSach, int soLuong, double donGia, double thanhTien){
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }
    public String getMaSach() {
        return maSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine();
        System.out.print("Nhap ten sach: ");
        tenSach = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
    }

    @Override
    public String toString() {
        return "Ma: " + maSach + ", Ten: " + tenSach + ", Don gia: " + donGia + ", SL: " + soLuong + ", Thanh tien: " + thanhTien;
    }
}

