package exercise;

import java.util.Scanner;

public class Exercise02 {
    /*Tìm số ngày trong tháng*/
    public static void main() {
        System.out.println("-- Tìm số ngày trong tháng --");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số tháng bạn muốn tìm ngày: ");
        int month = Integer.parseInt(scanner.nextLine());

        findDayInMonth(month);
    }

    private static void findDayInMonth(int month) {
        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12:
                System.out.printf("Tháng %d có 31 ngày.", month);
                break;
            case 4, 6, 9, 11:
                System.out.printf("Tháng %d có 30 ngày.", month);
                break;
            case 2:
                System.out.printf("Tháng %d có 28 hoặc 29 ngày.", month);
                break;
            default:
                System.out.println("Tháng không hợp lệ.");
        }
    }
}
