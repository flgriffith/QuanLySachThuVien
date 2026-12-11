package BTT9;
import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> ds = new ArrayList<>();

        int chon;
        do {
            System.out.println("\n===== QUAN LY SACH THU VIEN =====");
            System.out.println("1. Nhap sach giao khoa");
            System.out.println("2. Nhap sach tham khao");
            System.out.println("3. Xuat danh sach");
            System.out.println("4. Tong thanh tien tung loai");
            System.out.println("5. Trung binh cong don gia sach tham khao");
            System.out.println("6. Xuat sach giao khoa cua nha xuat ban X");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    SachGiaoKhoa gk = new SachGiaoKhoa();
                    gk.nhap(sc);
                    ds.add(gk);
                    break;

                case 2:
                    SachThamKhao tk = new SachThamKhao();
                    tk.nhap(sc);
                    ds.add(tk);
                    break;

                case 3:
                    if (ds.isEmpty()) {
                        System.out.println("Danh sach rong.");
                    }
                    for (Sach s : ds) {
                        s.xuat();
                    }
                    break;

                case 4:
                    double tongGK = 0, tongTK = 0;
                    for (Sach s : ds) {
                        if (s instanceof SachGiaoKhoa) {
                            tongGK += s.tinhThanhTien();
                        } else if (s instanceof SachThamKhao) {
                            tongTK += s.tinhThanhTien();
                        }
                    }
                    System.out.printf("Tong thanh tien sach giao khoa: %.0f%n", tongGK);
                    System.out.printf("Tong thanh tien sach tham khao: %.0f%n", tongTK);
                    break;

                case 5:
                    double tongGia = 0;
                    int dem = 0;
                    for (Sach s : ds) {
                        if (s instanceof SachThamKhao) {
                            tongGia += s.getDonGia();
                            dem++;
                        }
                    }
                    if (dem == 0) {
                        System.out.println("Chua co sach tham khao.");
                    } else {
                        System.out.printf("Trung binh cong don gia sach tham khao: %.2f%n", tongGia / dem);
                    }
                    break;

                case 6:
                    System.out.print("Nhap nha xuat ban X: ");
                    String x = sc.nextLine();
                    boolean coSach = false;
                    for (Sach s : ds) {
                        if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(x)) {
                            s.xuat();
                            coSach = true;
                        }
                    }
                    if (!coSach) {
                        System.out.println("Khong co sach giao khoa cua NXB " + x);
                    }
                    break;

                case 0:
                    System.out.println("Tam biet!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);

        sc.close();
    }
}