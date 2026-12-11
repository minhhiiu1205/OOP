package chuong2;

import java.util.Scanner;

public class bai3{
    String hoTen;
    int canCuocCongDan;
        public bai3() {
        System.out.println("Cao Minh Hieu");
        System.out.println("072208003266");
    }
    public bai3(String hoTen, int canCuocCongDan) {
        this.hoTen = hoTen;
        this.canCuocCongDan = canCuocCongDan;
    }
    void nhapThongTin() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();

        System.out.print("Nhap can cuoc cong dan: ");
        canCuocCongDan = sc.nextInt();
    }
    void xuatThongTin() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Can cuoc cong dan: " + canCuocCongDan);
    }
        public static void main(String[] args) {

            bai3 d = new bai3();
            d.nhapThongTin();
            System.out.println("\n");
            d.xuatThongTin();
        }
}

