package exercise04;

public class Exercise04 {
    public static void main(String[] args) {
        int a = 15;
        int b = 8;
        int sum = a + b;
        int diff = a - b;
        int product = a * b;
        int quotient = a/ b;
        int remainder = a % b;

        System.out.printf("Giá trị a: %d%n",a);
        System.out.printf("Giá trị b: %d%n",b);
        System.out.printf("Tổng a và b: %d%n",sum);
        System.out.printf("Hiệu a và b: %d%n",diff);
        System.out.printf("Tích của a và b: %d%n",product);
        System.out.printf("Thương của a và b: %d%n",quotient);
        System.out.printf("Phần dư khi chia a và b: %d%n",remainder);
    }
}
