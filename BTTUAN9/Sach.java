package BTTUAN9;
import java.util.Scanner;

public class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public void nhap(Scanner scanner) {
        System.out.print("NHAP MA SACH: ");
        maSach = scanner.nextLine();
        System.out.print("NHAP NGAY (dd/mm/yyyy): ");
        ngayNhap = scanner.nextLine();
        System.out.print("NHAP DON GIA: ");
        donGia = Double.parseDouble(scanner.nextLine());
        System.out.print("NHAP SO LUONG: ");
        soLuong = Integer.parseInt(scanner.nextLine());
        System.out.print("NHAP NHA XUAT BAN: ");
        nhaXuatBan = scanner.nextLine();
    }

    public void xuat() {
        System.out.printf("MA SACH: %-10s, NGAY NHAP: %-12s , DON GIA: %-10.2f , SO LUONG: %-5d | NXB: %-15s", 
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }

    public double tinhThanhTien() {
        return 0;
    }
}