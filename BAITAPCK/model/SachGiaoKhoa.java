package model;

public class SachGiaoKhoa extends Sach {
    private boolean tinhTrangMoi;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan,
                        int namXuatBan, double donGia, int soLuong, boolean tinhTrangMoi) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
        this.tinhTrangMoi = tinhTrangMoi;
    }

    public boolean isTinhTrangMoi() {
        return tinhTrangMoi;
    }

    public void setTinhTrangMoi(boolean tinhTrangMoi) {
        this.tinhTrangMoi = tinhTrangMoi;
    }

    @Override
    public String getLoaiSach() {
        return "SGK";
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrangMoi) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileString() {
        return String.join(
                ";",
                "SGK",
                getMaSach(),
                getTenSach(),
                getNhaXuatBan(),
                String.valueOf(getNamXuatBan()),
                String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()),
                String.valueOf(tinhTrangMoi)
        );
    }

    @Override
    public String toString() {
        String trangThai = tinhTrangMoi ? "Moi" : "Cu";
        return super.toString() + " | Tinh trang: " + trangThai;
    }
}