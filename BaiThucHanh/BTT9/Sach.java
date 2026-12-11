package BTT9;
import java.util.Scanner;

public abstract class Sach implements IThanhTien {
    protected String maSach;
    protected int ngay, thang, nam;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, int ngay, int thang, int nam,
                double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngay = ngay;
        this.thang = thang;
        this.nam = nam;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getMaSach() { return maSach; }
    public double getDonGia() { return donGia; }
    public int getSoLuong() { return soLuong; }
    public String getNhaXuatBan() { return nhaXuatBan; }

    public void nhap(Scanner sc) {
        System.out.print("Ma sach: ");
        maSach = sc.nextLine();
        System.out.print("Ngay nhap (ngay): ");
        ngay = sc.nextInt();
        System.out.print("Ngay nhap (thang): ");
        thang = sc.nextInt();
        System.out.print("Ngay nhap (nam): ");
        nam = sc.nextInt();
        System.out.print("Don gia: ");
        donGia = sc.nextDouble();
        System.out.print("So luong: ");
        soLuong = sc.nextInt();
        sc.nextLine();
        System.out.print("Nha xuat ban: ");
        nhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.print("Ma: " + maSach
                + " | Ngay nhap: " + ngay + "/" + thang + "/" + nam
                + " | Don gia: " + donGia
                + " | SL: " + soLuong
                + " | NXB: " + nhaXuatBan);
    }
}