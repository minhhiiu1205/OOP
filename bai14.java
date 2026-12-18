package chuong2;

import java.util.Scanner;

public class bai14 {
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public bai14() {
    }

    public bai14(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {
        setMaNhanVien(maNhanVien);
        setHoTen(hoTen);
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("Loi: Luong co ban phai lon hon 0!");
        }
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        } else {
            System.out.println("Loi: So ngay cong khong duoc nho hon 0 va khong duoc lon hon 31!");
        }
    }

    public double tinhLuong() {
        return luongCoBan * soNgayCong;
    }

    public void hienThiThongTin() {
        System.out.println("Ma NV: " + maNhanVien
                + "  Ho ten: " + hoTen
                + "  Luong co ban: " + luongCoBan
                + "  So ngay cong: " + soNgayCong
                + "  Luong: " + tinhLuong());
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma nhan vien: ");
        setMaNhanVien(sc.nextLine().trim());

        System.out.print("Nhap ho ten: ");
        setHoTen(sc.nextLine().trim());

        while (true) {
            try {
                System.out.print("Nhap luong co ban: ");
                double luong = Double.parseDouble(sc.nextLine().trim());
                if (luong > 0) {
                    setLuongCoBan(luong);
                    break;
                }
                System.out.println("Loi: Luong co ban phai lon hon 0!");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so hop le!");
            }
        }

        while (true) {
            try {
                System.out.print("Nhap so ngay cong: ");
                int ngayCong = Integer.parseInt(sc.nextLine().trim());
                if (ngayCong >= 0 && ngayCong <= 31) {
                    setSoNgayCong(ngayCong);
                    break;
                }
                System.out.println("Loi: So ngay cong khong duoc nho hon 0 va khong duoc lon hon 31!");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen hop le!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        bai14 nv = new bai14();
        nv.nhap(sc);
        nv.hienThiThongTin();


        sc.close();
    }
}