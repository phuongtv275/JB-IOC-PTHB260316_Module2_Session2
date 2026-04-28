package exercise;

import java.util.Scanner;

public class Exercise01 {
    /*Viết chương trình Java để tính tổng các số từ 1 đến một số nguyên dương N được nhập vào từ người dùng.
    Chương trình sẽ sử dụng vòng lặp for để tính tổng, sau đó in kết quả ra màn hình*/

    public void main() {
        System.out.println("--- Chương trình tính tổng các số nguyên từ 1 đến N ---");

        Scanner scanner  = new Scanner(System.in);
        /*Nhập số nguyên dương N từ bàn phím*/
        System.out.print("Nhập giá trị N: ");
        int n = Integer.parseInt(scanner.nextLine());

        if ( n > 0 ) {
            System.out.printf("Tổng các số từ 1 đến %d là %d.", n, calc_sum1(n));
        } else {
            System.out.println("Số nhập vào không hợp lệ.");
        }

    };

    private int calc_sum1(int n) {
        /*
        Cách 1: sử dụng vòng lặp
        */
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        };

        /*
        int i = 1;
        while (i <= n) {
            sum += i;
            i++
        };

        int i = 1;
        do {
            sum += i;
            i++;
        } while (i <= n);
         */

        return sum;
    };

    private int calc_sum2(int n) {
        /*
        Cách 2: sử dụng công thức:
        1 + 2 + ... + n = n(n+1)2
        */
        return (n*(n+1))/2;
    };
}
