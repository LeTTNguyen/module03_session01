package exercise05;

import java.util.Scanner;

public class Exercise05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập tử số thứ 1: ");
        int a = sc.nextInt();
        System.out.print("Nhập mẫu số thứ 1: ");
        int b = sc.nextInt();

        System.out.print("Nhập tử số thứ 2: ");
        int c = sc.nextInt();
        System.out.print("Nhập mẫu số thứ 2: ");
        int d = sc.nextInt();

        if (b == 0 || d==0) {
            System.out.println("Mẫu số không được bằng 0!");
            return;
        }
        int tu = a * d + c * b;
        int mau = b * d;
        System.out.println("Tổng hai phân số = " + tu + "/" + mau);
        sc.close();
    }
}
