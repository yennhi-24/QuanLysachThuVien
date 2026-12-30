package model;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan,
                        int namXuatBan, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0 || thue > 1) {
            throw new IllegalArgumentException("Thue phai trong khoang 0.0 - 1.0.");
        }
        this.thue = thue;
    }

    @Override
    public String getLoaiSach() {
        return "STK";
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue * getDonGia();
    }

    @Override
    public String toFileString() {
        return String.join(
                ";",
                "STK",
                getMaSach(),
                getTenSach(),
                getNhaXuatBan(),
                String.valueOf(getNamXuatBan()),
                String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()),
                String.valueOf(thue)
        );
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Thue: %.0f%%", thue * 100);
    }
}
