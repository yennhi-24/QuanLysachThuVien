package model;

import java.util.Objects;

public abstract class Sach implements IThanhTien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan,
                int namXuatBan, double donGia, int soLuong) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong.");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten sach khong duoc de trong.");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc de trong.");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        if (namXuatBan < 1900 || namXuatBan > 2026) {
            throw new IllegalArgumentException("Nam xuat ban phai trong khoang 1900 - 2026.");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am.");
        }
        this.soLuong = soLuong;
    }

    public abstract String getLoaiSach();

    public abstract String toFileString();

    @Override
    public String toString() {
        return String.format(
                "[%s] Ma: %s | Ten: %s | NXB: %s | Nam: %d | Gia: %.0f | SL: %d | Thanh tien: %.0f",
                getLoaiSach(), maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong, tinhThanhTien()
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Sach sach)) {
            return false;
        }
        return Objects.equals(maSach, sach.maSach);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maSach);
    }
}