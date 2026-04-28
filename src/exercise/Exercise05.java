package exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exercise05 {
    /*Đọc số thành chữ (3 chữ số)*/
    public static void main() {
        System.out.println("-- Đọc số thành chữ (3 chữ số) --");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số bạn muốn đọc thành chữ: ");
        int number = Integer.parseInt(scanner.nextLine());

        if (number < 100 || number > 999) {
            System.out.println("Số nhập vào không hợp lệ.");
        } else {
            int hundred = number / 100;
            int tens = number % 100 / 10;
            int units = number % 10;

            String text = capitalize(convertNumToText(hundred)) + " trăm";

            if (tens == 0) {
                if (units != 0) {
                    text += " lẻ " + convertNumToText(units) + ".";
                } else {
                    text += ".";
                }
            } else {
                if (tens == 1) {
                    text += " mười";
                } else {
                    text += " " + convertNumToText(tens) + " mươi";
                }
                if (units == 0) {
                    text += ".";
                } else if (units == 5) {
                    text += " lăm.";
                } else {
                    text += " " + convertNumToText(units) + ".";
                }
            }
            System.out.println(text);
        }
    }

    private static String convertNumToText(int number) {
        return switch (number) {
            case 1 -> "một";
            case 2 -> "hai";
            case 3 -> "ba";
            case 4 -> "bốn";
            case 5 -> "năm";
            case 6 -> "sáu";
            case 7 -> "bảy";
            case 8 -> "tám";
            case 9 -> "chín";
            default -> "không";
        };
    }

    private static String capitalize(String text) {
        if (text == null || text.isEmpty()) return text;
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }
}
