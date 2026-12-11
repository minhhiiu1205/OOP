package chuong2;
import java.util.Scanner;
public class bai4 {
    int x;
    int y;

    public bai4(int x, int y) {
        this.x = x;
        this.y = y;
    }
    int tinhTong() {
        return x + y;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap x: ");
        int x = sc.nextInt();
        System.out.print("Nhap y: ");
        int y = sc.nextInt();
        bai4 pt = new bai4(x, y);
        System.out.println("Tong h: " + pt.tinhTong());

    }
}
