package chuong2;
import java.util.Scanner;
public class bai6 {
    double chieuDai;
    double chieuRong;
    public bai6(double chieuDai, double chieuRong) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;

    }
    void isSquare() {
        if (chieuDai == chieuRong) {
            System.out.println("Hinh vuong");
        } else {
            System.out.println("Hinh chu nhat");
        }
    }
    double tinhDienTich() {
        return chieuDai * chieuRong;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        double chieuDai = sc.nextDouble();
        System.out.print("Nhap chieu rong: ");
        double chieuRong = sc.nextDouble();
        bai6 hcn = new bai6(chieuDai, chieuRong);
        System.out.println("Dien tich: " + hcn.tinhDienTich());
    }
}