import exception.KhongTimThaySachException;
import model.Sach;
import model.SachGiaoKhoa;
import model.SachThamKhao;
import service.DSSach;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String FILE_PATH = "SACH.TXT";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DSSach quanLy = new DSSach();
        int luaChon;

        do {
            inMenu();
            try {
                luaChon = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen.");
                luaChon = -1;
                continue;
            }

            try {
                switch (luaChon) {
                    case 1:
                        themSachMenu(scanner, quanLy);
                        break;
                    case 2:
                        quanLy.hienThiTatCa();
                        break;
                    case 3:
                        suaSachMenu(scanner, quanLy);
                        break;
                    case 4:
                        System.out.print("Nhap ma sach can xoa: ");
                        quanLy.xoaTheoMa(scanner.nextLine().trim());
                        System.out.println("Da xoa sach.");
                        break;
                    case 5:
                        System.out.print("Nhap tu khoa ten sach: ");
                        List<Sach> ketQua = quanLy.timTheoTen(scanner.nextLine().trim());
                        if (ketQua.isEmpty()) {
                            System.out.println("Khong tim thay sach.");
                        } else {
                            for (Sach sach : ketQua) {
                                System.out.println(sach);
                            }
                        }
                        break;
                    case 6:
                        System.out.print("Nhap ten NXB: ");
                        quanLy.xuatSGKTheoNXB(scanner.nextLine().trim());
                        break;
                    case 7:
                        inThongKe(quanLy);
                        break;
                    case 8:
                        quanLy.ghiFile(FILE_PATH);
                        System.out.println("Da ghi file " + FILE_PATH);
                        break;
                    case 9:
                        quanLy.docFile(FILE_PATH);
                        System.out.println("Da doc file " + FILE_PATH);
                        break;
                    case 0:
                        System.out.println("Thoat chuong trinh.");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le.");
                        break;
                }
            } catch (KhongTimThaySachException | IllegalArgumentException e) {
                System.out.println("Loi du lieu: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
            }
        } while (luaChon != 0);

        scanner.close();
    }

    private static void inMenu() {
        System.out.println("\n===== QUAN LY THU VIEN =====");
        System.out.println("1. Them sach (SGK / STK)");
        System.out.println("2. Hien thi danh sach");
        System.out.println("3. Sua thong tin sach");
        System.out.println("4. Xoa sach theo ma");
        System.out.println("5. Tim kiem theo ten");
        System.out.println("6. Xuat SGK theo NXB");
        System.out.println("7. Thong ke");
        System.out.println("8. Ghi file SACH.TXT");
        System.out.println("9. Doc file SACH.TXT");
        System.out.println("0. Thoat");
        System.out.print("Chon: ");
    }

    private static void themSachMenu(Scanner scanner, DSSach quanLy) {
        System.out.print("Loai sach (1: SGK, 2: STK): ");
        int loai = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Ma sach: ");
        String maSach = scanner.nextLine();
        System.out.print("Ten sach: ");
        String tenSach = scanner.nextLine();
        System.out.print("Nha xuat ban: ");
        String nhaXuatBan = scanner.nextLine();
        System.out.print("Nam xuat ban: ");
        int namXuatBan = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Don gia: ");
        double donGia = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("So luong: ");
        int soLuong = Integer.parseInt(scanner.nextLine().trim());

        if (loai == 1) {
            System.out.print("Sach moi? (true/false): ");
            boolean tinhTrangMoi = Boolean.parseBoolean(scanner.nextLine().trim());
            quanLy.themSach(new SachGiaoKhoa(
                    maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong, tinhTrangMoi
            ));
        } else if (loai == 2) {
            System.out.print("Thue (VD 0.05): ");
            double thue = Double.parseDouble(scanner.nextLine().trim());
            quanLy.themSach(new SachThamKhao(
                    maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong, thue
            ));
        } else {
            throw new IllegalArgumentException("Loai sach khong hop le.");
        }
        System.out.println("Them sach thanh cong.");
    }

    private static void suaSachMenu(Scanner scanner, DSSach quanLy) throws KhongTimThaySachException {
        System.out.print("Nhap ma sach can sua: ");
        String maSach = scanner.nextLine().trim();
        quanLy.timTheoMa(maSach);

        System.out.print("Ten moi: ");
        String tenMoi = scanner.nextLine();
        System.out.print("NXB moi: ");
        String nxbMoi = scanner.nextLine();
        System.out.print("Nam XB moi: ");
        int namMoi = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Don gia moi: ");
        double donGiaMoi = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("So luong moi: ");
        int soLuongMoi = Integer.parseInt(scanner.nextLine().trim());

        quanLy.suaSach(maSach, tenMoi, nxbMoi, namMoi, donGiaMoi, soLuongMoi);
        System.out.println("Cap nhat thanh cong.");
    }

    private static void inThongKe(DSSach quanLy) {
        System.out.printf("Tong tien SGK: %.0f%n", quanLy.tinhTongTienSGK());
        System.out.printf("Tong tien STK: %.0f%n", quanLy.tinhTongTienSTK());
        System.out.printf("Tong tien tat ca: %.0f%n", quanLy.tinhTongTienTatCa());
        System.out.printf("Trung binh don gia STK: %.2f%n", quanLy.tinhTrungBinhDonGiaSTK());
    }
}