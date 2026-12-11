package chuong2;
import java.util.Scanner;

public class baitap1{
    String hoTen;
    int maSV;

    public baitap1() {
        System.out.println("Cao Minh Hieu");
        System.out.println("501260394");
    }

        public baitap1(int maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        }
        void nhap() {
            Scanner sc = new Scanner(System.in);
            this.hoTen = sc.nextLine();
            this.maSV = sc.nextInt();
        }
        void hienthi() {
            System.out.println("Ma SV: " + maSV + " - Ho ten: " + hoTen);
        }    
        public static void main(String[] args) {
            baitap1 sv1 = new baitap1();
            sv1.nhap();
            sv1.hienthi();
    }
}
