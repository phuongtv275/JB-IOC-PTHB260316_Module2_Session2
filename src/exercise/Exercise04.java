package exercise;

import java.util.Scanner;

public class Exercise04 {
    /*Kiểm tra tính hợp lệ của tam giác*/
    public static void main() {
        System.out.println("-- Kiểm tra tính hợp lệ của tam giác --");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chiều dài cạnh thứ nhất: ");
        float a = Float.parseFloat(scanner.nextLine());
        System.out.print("Nhập chiều dài cạnh thứ hai: ");
        float b = Float.parseFloat(scanner.nextLine());
        System.out.print("Nhập chiều dài cạnh thứ ba: ");
        float c = Float.parseFloat(scanner.nextLine());

        checkTypeOfTriangle(a, b, c);
    }

    private static void checkTypeOfTriangle(float a, float b, float c) {

        if (a <= 0 || b <= 0 || c <= 0 ||
                a + b <= c || b + c <= a || c + a <= b) {
            System.out.println("Ba cạnh không tạo thành tam giác.");
        } else {
            if (a == b && b == c) {
                System.out.println("Đây là tam giác đều.");
            } else if (a == b || b == c || c == a) {
                System.out.println("Đây là tam giác cân.");
            } else if (a*a + b*b == c*c || b*b + c*c == a*a || c*c + a*a == b*b) {
                System.out.println("Đây là tam giác vuông.");
            } else System.out.println("Đây là tam giác thường.");
        }
    }
}
