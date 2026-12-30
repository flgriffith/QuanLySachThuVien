package BaiTapCuoiKi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static DsSach dsSach = new DsSach();
    static final String FILE = "SACH.TXT";

    // Doc so nguyen an toan, nhap sai thi bao va nhap lai
    static int docInt(String hoi) {
        while (true) {
            System.out.print(hoi);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen.");
            }
        }
    }

    static double docDouble(String hoi) {
        while (true) {
            System.out.print(hoi);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so.");
            }
        }
    }

    static String docChuoi(String hoi) {
        System.out.print(hoi);
        return sc.nextLine();
    }

    static void nhapSach(boolean giaoKhoa) {
        try {
            String ma = docChuoi("Ma sach: ");
            String td = docChuoi("Tieu de: ");
            String tg = docChuoi("Tac gia: ");
            int namXB = docInt("Nam xuat ban: ");
            int ngay = docInt("Ngay nhap (ngay): ");
            int thang = docInt("Ngay nhap (thang): ");
            int nam = docInt("Ngay nhap (nam): ");
            double gia = docDouble("Don gia: ");
            int sl = docInt("So luong: ");
            String nxb = docChuoi("Nha xuat ban: ");

            Sach s;
            if (giaoKhoa) {
                boolean moi = docInt("Tinh trang (1. Moi, 2. Cu): ") == 1;
                s = new SachGiaoKhoa(ma, td, tg, namXB, ngay, thang, nam, gia, sl, nxb, moi);
            } else {
                double thue = docDouble("Thue: ");
                s = new SachThamKhao(ma, td, tg, namXB, ngay, thang, nam, gia, sl, nxb, thue);
            }
            dsSach.them(s);
            System.out.println("Da them sach.");
        } catch (SachException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    static void inDanhSach(ArrayList<Sach> list) {
        if (list.isEmpty()) {
            System.out.println("Khong co sach nao.");
        }
        for (Sach s : list) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n===== QUAN LY THU VIEN =====");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Hien thi danh sach");
            System.out.println("4. Tim sach theo ma");
            System.out.println("5. Tim sach theo ten");
            System.out.println("6. Sua don gia, so luong");
            System.out.println("7. Xoa sach");
            System.out.println("8. Thong ke tong tien");
            System.out.println("9. Trung binh don gia sach tham khao");
            System.out.println("10. Sach giao khoa theo nha xuat ban");
            System.out.println("11. Ghi file SACH.TXT");
            System.out.println("12. Doc file SACH.TXT");
            System.out.println("0. Thoat");
            chon = docInt("Nhap lua chon: ");

            try {
                switch (chon) {
                    case 1:
                        nhapSach(true);
                        break;
                    case 2:
                        nhapSach(false);
                        break;
                    case 3:
                        dsSach.hienThi();
                        break;
                    case 4:
                        System.out.println(dsSach.timTheoMa(docChuoi("Nhap ma can tim: ")));
                        break;
                    case 5:
                        inDanhSach(dsSach.timTheoTen(docChuoi("Nhap tu khoa: ")));
                        break;
                    case 6:
                        String maSua = docChuoi("Nhap ma can sua: ");
                        double giaMoi = docDouble("Don gia moi: ");
                        int slMoi = docInt("So luong moi: ");
                        dsSach.sua(maSua, giaMoi, slMoi);
                        System.out.println("Da cap nhat.");
                        break;
                    case 7:
                        dsSach.xoa(docChuoi("Nhap ma can xoa: "));
                        System.out.println("Da xoa.");
                        break;
                    case 8:
                        System.out.printf("Tong tien sach giao khoa: %,.0f%n", dsSach.tongTienGiaoKhoa());
                        System.out.printf("Tong tien sach tham khao: %,.0f%n", dsSach.tongTienThamKhao());
                        System.out.printf("Tong tien tat ca sach: %,.0f%n", dsSach.tongTienTatCa());
                        break;
                    case 9:
                        System.out.printf("Trung binh don gia sach tham khao: %,.2f%n",
                                dsSach.trungBinhDonGiaThamKhao());
                        break;
                    case 10:
                        inDanhSach(dsSach.giaoKhoaTheoNXB(docChuoi("Nhap nha xuat ban X: ")));
                        break;
                    case 11:
                        dsSach.ghiFile(FILE);
                        System.out.println("Da ghi " + dsSach.soLuongSach() + " sach vao " + FILE);
                        break;
                    case 12:
                        int loi = dsSach.docFile(FILE);
                        System.out.println("Da doc " + dsSach.soLuongSach() + " sach, "
                                + loi + " dong loi.");
                        break;
                    case 0:
                        System.out.println("Tam biet!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (SachException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi file: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}
