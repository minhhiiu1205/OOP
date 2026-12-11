package chuong2;
public class bai2 {
    int x;
    int y;
        public bai2() {
            this.x = 0;
            this.y = 0;
        }
        public void khoigan(int a, int b) {
            this.x = a;
            this.y = b;
        }   
        public void dichuyen(int dx, int dy) {
            this.x += dx;
            this.y += dy;
        }
            public void hienthi() {
                System.out.print("Toa do: ");
                System.out.print("(x, y) = (" + x + "," + y + ")\n");
            }
            public static void main(String[] args) {
            bai2 p1 = new bai2(); 

                p1.khoigan(3, 5);
                p1.hienthi();

                p1.dichuyen(2, 5);
                p1.hienthi();
                System.out.print("\n");
                }
            }

