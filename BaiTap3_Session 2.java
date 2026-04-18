import java.util.Scanner;

public class BaiTap3_Session2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nguyên n: ");
        int n = sc.nextInt();
        if (n<0) {
            n= -n;
        }
        int sum= 0;
            while (n>0){
                int digit = n% 10;
                sum += digit;
                n=n/10;
            }
            System.out.println("Tổng chữ số = " + sum);
        }
    }

