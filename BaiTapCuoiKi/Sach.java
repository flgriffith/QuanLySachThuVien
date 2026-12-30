package BaiTapCuoiKi;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.Year;

public abstract class Sach implements ITinhTien {
    // Dong goi
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private String nhaXuatBan;
    private int namXuatBan;
    private int ngay, thang, nam;   // ngay nhap
    private double donGia;
    private int soLuong;

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                int ngay, int thang, int nam, double donGia, int soLuong,
                String nhaXuatBan) throws SachException {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setTacGia(tacGia);
        setNamXuatBan(namXuatBan);
        setNgayNhap(ngay, thang, nam);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    // ===== Getter =====
    public String getMaSach() { return maSach; }
    public String getTieuDe() { return tieuDe; }
    public String getTacGia() { return tacGia; }
    public String getNhaXuatBan() { return nhaXuatBan; }
    public int getNamXuatBan() { return namXuatBan; }
    public int getNgay() { return ngay; }
    public int getThang() { return thang; }
    public int getNam() { return nam; }
    public double getDonGia() { return donGia; }
    public int getSoLuong() { return soLuong; }

    // ===== Setter co kiem tra, nem ngoai le khi sai =====
    public void setMaSach(String maSach) throws SachException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new SachException("Ma sach khong duoc de trong.");
        }
        this.maSach = maSach.trim();
    }

    public void setTieuDe(String tieuDe) throws SachException {
        if (tieuDe == null || tieuDe.trim().isEmpty()) {
            throw new SachException("Tieu de khong duoc de trong.");
        }
        this.tieuDe = tieuDe.trim();
    }

    public void setTacGia(String tacGia) throws SachException {
        if (tacGia == null || tacGia.trim().isEmpty()) {
            throw new SachException("Tac gia khong duoc de trong.");
        }
        this.tacGia = tacGia.trim();
    }

    public void setNhaXuatBan(String nhaXuatBan) throws SachException {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new SachException("Nha xuat ban khong duoc de trong.");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public void setNamXuatBan(int namXuatBan) throws SachException {
        int hienTai = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > hienTai) {
            throw new SachException("Nam xuat ban phai tu 1 den " + hienTai + ".");
        }
        this.namXuatBan = namXuatBan;
    }

    public void setNgayNhap(int ngay, int thang, int nam) throws SachException {
        try {
            LocalDate.of(nam, thang, ngay);   // kiem tra ngay thang hop le
        } catch (DateTimeException e) {
            throw new SachException("Ngay nhap khong hop le: " + ngay + "/" + thang + "/" + nam);
        }
        this.ngay = ngay;
        this.thang = thang;
        this.nam = nam;
    }

    public void setDonGia(double donGia) throws SachException {
        if (donGia <= 0) {
            throw new SachException("Don gia phai lon hon 0.");
        }
        this.donGia = donGia;
    }

    public void setSoLuong(int soLuong) throws SachException {
        if (soLuong < 0) {
            throw new SachException("So luong khong duoc am.");
        }
        this.soLuong = soLuong;
    }

    public abstract String toFileString();

    // Ghi de toString cua Object
    @Override
    public String toString() {
        return "Ma: " + maSach + " | " + tieuDe + " | " + tacGia
                + " | NamXB: " + namXuatBan
                + " | Nhap: " + ngay + "/" + thang + "/" + nam
                + " | Gia: " + String.format("%,.0f", donGia)
                + " | SL: " + soLuong
                + " | NXB: " + nhaXuatBan;
    }

    protected String chung(String loai) {
        return loai + ";" + maSach + ";" + tieuDe + ";" + tacGia + ";" + namXuatBan + ";"
                + ngay + ";" + thang + ";" + nam + ";" + donGia + ";" + soLuong + ";" + nhaXuatBan;
    }
}