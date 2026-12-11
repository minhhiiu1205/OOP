package chuong2;

import java.util.Scanner;

public class bai5 {
    String hoTen;
    double diemToan;
    double diemHoa;

    public bai5(String hoTen, double diemToan, double diemHoa) {
        this.hoTen = hoTen;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }
    double tinhTrungBinh() {
        return (diemToan + diemHoa) / 2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        String hoTen = sc.nextLine();
        System.out.print("Nhap diem toan: ");
        double diemToan = sc.nextDouble();
        System.out.print("Nhap diem hoa: ");
        double diemHoa = sc.nextDouble();
        bai5 sv = new bai5(hoTen, diemToan, diemHoa);
        System.out.println("Trung binh: " + sv.tinhTrungBinh());

    }
}