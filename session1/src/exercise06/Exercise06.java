package exercise06;

import java.util.Scanner;

public class Exercise06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chiều rộng: ");
        float width = sc.nextFloat();
        System.out.print("Nhập chiều cao: ");
        float height = sc.nextFloat();

        float area = width * height;
        float circumference = (width + height) * 2;

        System.out.printf("Diện tích hcn = %.2f và chu vi hcm = %.2f",area, circumference);
    }
}
