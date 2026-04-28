package exercise;

import java.util.Scanner;

public class Exercise03 {
    /*Tính tổng các chữ số của một số nguyên*/
    public static void main() {
        System.out.println("-- Tính tổng các chữ số của một số nguyên --");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số nguyên bạn muốn tính tổng các chữ số: ");
        int n = Integer.parseInt(scanner.nextLine());
        System.out.printf("Tổng các chữ số là %d.", calcSumOfNumber(n));
    };

    private static int calcSumOfNumber(int n) {
        n = Math.abs(n);
        int sum = 0;

        while (n != 0) {
            sum += n % 10;
            n/=10;
        };
        return sum;
    };
}
