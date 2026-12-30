package BaiTapCuoiKi;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DsSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public int soLuongSach() { return ds.size(); }

    // ===== Them (khong cho trung ma) =====
    public void them(Sach s) throws SachException {
        for (Sach x : ds) {
            if (x.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                throw new SachException("Ma sach " + s.getMaSach() + " da ton tai.");
            }
        }
        ds.add(s);
    }

    // ===== Tim theo ma (khong thay thi nem ngoai le) =====
    public Sach timTheoMa(String ma) throws SachException {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                return s;
            }
        }
        throw new SachException("Khong tim thay sach co ma: " + ma);
    }

    // ===== Tim theo ten (chua tu khoa) =====
    public ArrayList<Sach> timTheoTen(String tuKhoa) {
        ArrayList<Sach> kq = new ArrayList<>();
        for (Sach s : ds) {
            if (s.getTieuDe().toLowerCase().contains(tuKhoa.toLowerCase())) {
                kq.add(s);
            }
        }
        return kq;
    }

    // ===== Sua don gia, so luong =====
    public void sua(String ma, double donGiaMoi, int soLuongMoi) throws SachException {
        Sach s = timTheoMa(ma);
        s.setDonGia(donGiaMoi);
        s.setSoLuong(soLuongMoi);
    }

    // ===== Xoa =====
    public void xoa(String ma) throws SachException {
        ds.remove(timTheoMa(ma));
    }

    // ===== Hien thi  =====
    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    // ===== Thong ke =====
    public double tongTienGiaoKhoa() {
        double t = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) t += s.tinhThanhTien();
        }
        return t;
    }

    public double tongTienThamKhao() {
        double t = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) t += s.tinhThanhTien();
        }
        return t;
    }

    public double tongTienTatCa() {
        double t = 0;
        for (ITinhTien s : ds) {
            t += s.tinhThanhTien();   // da hinh qua interface
        }
        return t;
    }

    public double trungBinhDonGiaThamKhao() throws SachException {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new SachException("Chua co sach tham khao.");
        }
        return tong / dem;
    }

    public ArrayList<Sach> giaoKhoaTheoNXB(String nxb) {
        ArrayList<Sach> kq = new ArrayList<>();
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                kq.add(s);
            }
        }
        return kq;
    }

    // =====  SACH.TXT =====
    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : ds) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    // ===== Doc file, Check du lieu =====
    // So dong loi (bo qua)
    public int docFile(String tenFile) throws IOException {
        ds.clear();
        int loi = 0, dong = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                dong++;
                if (line.trim().isEmpty()) continue;
                try {
                    them(parse(line));
                } catch (SachException e) {
                    loi++;
                    System.out.println("Dong " + dong + " bi loi: " + e.getMessage());
                }
            }
        }
        return loi;
    }

    private Sach parse(String line) throws SachException {
        String[] p = line.split(";");
        if (p.length != 12) {
            throw new SachException("Sai so truong (can 12, co " + p.length + ").");
        }
        try {
            String ma = p[1], td = p[2], tg = p[3], nxb = p[10];
            int namXB = Integer.parseInt(p[4]);
            int ngay = Integer.parseInt(p[5]);
            int thang = Integer.parseInt(p[6]);
            int nam = Integer.parseInt(p[7]);
            double gia = Double.parseDouble(p[8]);
            int sl = Integer.parseInt(p[9]);

            if (p[0].equals("GK")) {
                return new SachGiaoKhoa(ma, td, tg, namXB, ngay, thang, nam, gia, sl, nxb,
                        p[11].equals("MOI"));
            } else if (p[0].equals("TK")) {
                return new SachThamKhao(ma, td, tg, namXB, ngay, thang, nam, gia, sl, nxb,
                        Double.parseDouble(p[11]));
            } else {
                throw new SachException("Loai sach khong hop le: " + p[0]);
            }
        } catch (NumberFormatException e) {
            throw new SachException("Sai dinh dang so.");
        }
    }
}