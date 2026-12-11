package BTT9;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private boolean moi;   // true = moi, false = cu

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, int ngay, int thang, int nam,
                        double donGia, int soLuong, String nhaXuatBan, boolean moi) {
        super(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        this.moi = moi;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Tinh trang (1. Moi, 2. Cu): ");
        moi = (sc.nextInt() == 1);
        sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        if (moi) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public void xuat() {
        System.out.print("[Giao khoa] ");
        super.xuat();
        System.out.println(" | Tinh trang: " + (moi ? "Moi" : "Cu")
                + " | Thanh tien: " + tinhThanhTien());
    }
}