package exercise;

import java.util.Scanner;

public class Exercise06 {
    /*Xác định số Armstrong trong khoảng từ 0 đến N*/
    public static void main() {
        System.out.println("--- Xác định số Armstrong trong khoảng từ 0 đến N ---");

        int number = inputUntilValid();
        for  (int i = 0; i <= number; i++) {
            if (isArmstrongNumber(i)) {
                System.out.printf("%d ", i);
            }
        }

    }

    private static int inputUntilValid() {
        Scanner scanner  = new Scanner(System.in);
        int number = -1;
        while (number < 0) {
            System.out.print("Nhập giá trị N: ");
            number = Integer.parseInt(scanner.nextLine());
            if (number < 0) {
                System.out.println("Số nhập vào không hợp lệ! Vui lòng nhập lại.");
            }
        }
        return number;
    }

    private static boolean isArmstrongNumber(int number) {
        int temp = number;
        int sum = 0;
        int power = String.valueOf(number).length();
        while (temp != 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, power);
            temp = temp / 10;
        }
        return sum == number;
    }
}
