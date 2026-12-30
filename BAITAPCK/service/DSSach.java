package service;

import exception.KhongTimThaySachException;
import model.Sach;
import model.SachGiaoKhoa;
import model.SachThamKhao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DSSach {
    private final ArrayList<Sach> danhSach = new ArrayList<>();

    public void themSach(Sach sach) {
        if (sach == null) {
            throw new IllegalArgumentException("Doi tuong sach khong duoc null.");
        }
        if (timTheoMaNoiBo(sach.getMaSach()) != null) {
            throw new IllegalArgumentException("Ma sach da ton tai: " + sach.getMaSach());
        }
        danhSach.add(sach);
    }

    private Sach timTheoMaNoiBo(String maSach) {
        for (Sach sach : danhSach) {
            if (sach.getMaSach().equalsIgnoreCase(maSach)) {
                return sach;
            }
        }
        return null;
    }

    public Sach timTheoMa(String maSach) throws KhongTimThaySachException {
        Sach sach = timTheoMaNoiBo(maSach);
        if (sach == null) {
            throw new KhongTimThaySachException("Khong tim thay sach co ma: " + maSach);
        }
        return sach;
    }

    public List<Sach> timTheoTen(String tuKhoa) {
        String key = tuKhoa.toLowerCase();
        List<Sach> ketQua = new ArrayList<>();
        for (Sach sach : danhSach) {
            if (sach.getTenSach().toLowerCase().contains(key)) {
                ketQua.add(sach);
            }
        }
        return ketQua;
    }

    public void xoaTheoMa(String maSach) throws KhongTimThaySachException {
        Sach sach = timTheoMa(maSach);
        danhSach.remove(sach);
    }

    public void suaSach(String maSach, String tenMoi, String nxbMoi,
                        int namMoi, double donGiaMoi, int soLuongMoi)
            throws KhongTimThaySachException {
        Sach sach = timTheoMa(maSach);
        sach.setTenSach(tenMoi);
        sach.setNhaXuatBan(nxbMoi);
        sach.setNamXuatBan(namMoi);
        sach.setDonGia(donGiaMoi);
        sach.setSoLuong(soLuongMoi);
    }

    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach rong.");
            return;
        }
        for (Sach sach : danhSach) {
            System.out.println(sach);
        }
    }

    public void xuatSGKTheoNXB(String nhaXuatBan) {
        boolean coKetQua = false;
        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa sgk
                    && sgk.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {
                System.out.println(sgk);
                coKetQua = true;
            }
        }
        if (!coKetQua) {
            System.out.println("Khong co sach giao khoa nao thuoc NXB: " + nhaXuatBan);
        }
    }

    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa) {
                tong += sach.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach sach : danhSach) {
            if (sach instanceof SachThamKhao) {
                tong += sach.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienTatCa() {
        double tong = 0;
        for (Sach sach : danhSach) {
            tong += sach.tinhThanhTien();
        }
        return tong;
    }

    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach sach : danhSach) {
            if (sach instanceof SachThamKhao stk) {
                tongDonGia += stk.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            return 0;
        }
        return tongDonGia / dem;
    }

    public void ghiFile(String duongDan) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(duongDan))) {
            for (Sach sach : danhSach) {
                writer.write(sach.toFileString());
                writer.newLine();
            }
        }
    }

    public void docFile(String duongDan) throws IOException {
        File file = new File(duongDan);
        if (!file.exists()) {
            throw new IOException("File khong ton tai: " + duongDan);
        }

        ArrayList<Sach> danhSachTam = new ArrayList<>();
        int soDong = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                soDong++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length < 8) {
                    System.err.println("Bo qua dong loi dinh dang tai dong " + soDong);
                    continue;
                }
                try {
                    String loai = parts[0].trim();
                    String maSach = parts[1].trim();
                    String tenSach = parts[2].trim();
                    String nhaXuatBan = parts[3].trim();
                    int namXuatBan = Integer.parseInt(parts[4].trim());
                    double donGia = Double.parseDouble(parts[5].trim());
                    int soLuong = Integer.parseInt(parts[6].trim());

                    if ("SGK".equalsIgnoreCase(loai)) {
                        boolean tinhTrangMoi = Boolean.parseBoolean(parts[7].trim());
                        danhSachTam.add(new SachGiaoKhoa(
                                maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong, tinhTrangMoi
                        ));
                    } else if ("STK".equalsIgnoreCase(loai)) {
                        double thue = Double.parseDouble(parts[7].trim());
                        danhSachTam.add(new SachThamKhao(
                                maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong, thue
                        ));
                    } else {
                        System.err.println("Loai sach khong hop le tai dong " + soDong);
                    }
                } catch (IllegalArgumentException ex) {
                    System.err.println("Loi du lieu tai dong " + soDong + ": " + ex.getMessage());
                }
            }
        }

        danhSach.clear();
        danhSach.addAll(danhSachTam);
    }
}
