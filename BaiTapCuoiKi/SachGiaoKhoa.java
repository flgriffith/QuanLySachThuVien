package BaiTapCuoiKi;

public class SachGiaoKhoa extends Sach {
    private boolean moi;   // true = moi, false = cu

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        int ngay, int thang, int nam, double donGia, int soLuong,
                        String nhaXuatBan, boolean moi) throws SachException {
        super(maSach, tieuDe, tacGia, namXuatBan, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        this.moi = moi;
    }

    public boolean isMoi() { return moi; }
    public void setMoi(boolean moi) { this.moi = moi; }

    @Override
    public double tinhThanhTien() {
        if (moi) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toString() {
        return "[Giao khoa] " + super.toString()
                + " | Tinh trang: " + (moi ? "Moi" : "Cu")
                + " | Thanh tien: " + String.format("%,.0f", tinhThanhTien());
    }

    @Override
    public String toFileString() {
        return chung("GK") + ";" + (moi ? "MOI" : "CU");
    }
}