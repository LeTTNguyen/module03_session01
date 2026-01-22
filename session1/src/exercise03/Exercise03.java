package exercise03;
import java.util.Scanner;

public class Exercise03 {
    public static void main(String[] args) {
        double radius;
        double area;

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập bán kính của hình tròn: ");
        radius = sc.nextDouble();

        area = Math.PI * radius * radius;
        System.out.printf("Diện tích hình tròn có bán kính %.2f là: %.2f",radius,area);

        sc.close();
    }
    }
