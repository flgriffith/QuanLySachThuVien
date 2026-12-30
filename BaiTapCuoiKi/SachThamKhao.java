package BaiTapCuoiKi;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        int ngay, int thang, int nam, double donGia, int soLuong,
                        String nhaXuatBan, double thue) throws SachException {
        super(maSach, tieuDe, tacGia, namXuatBan, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() { return thue; }

    public void setThue(double thue) throws SachException {
        if (thue < 0) {
            throw new SachException("Thue khong duoc am.");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString() {
        return "[Tham khao] " + super.toString()
                + " | Thue: " + String.format("%,.0f", thue)
                + " | Thanh tien: " + String.format("%,.0f", tinhThanhTien());
    }

    @Override
    public String toFileString() {
        return chung("TK") + ";" + thue;
    }
}
