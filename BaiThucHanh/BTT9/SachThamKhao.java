package BTT9;
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, int ngay, int thang, int nam,
                        double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Thue: ");
        thue = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void xuat() {
        System.out.print("[Tham khao] ");
        super.xuat();
        System.out.println(" | Thue: " + thue
                + " | Thanh tien: " + tinhThanhTien());
    }
}