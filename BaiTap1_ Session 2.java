import java.util.Scanner;

public class Bài01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nguyên n: ");
        int n = sc.nextInt();
        if (n<= 1) { System.out.print("Số nhập vào không hợp lệ");
        } else {
            int tong = 0;
            for(int i = 1; i<= n; i++) {
                tong += i;
            }
            System.out.println("Tổng từ 1 đến " + n + " là: " + tong);
        }
    }
    }
