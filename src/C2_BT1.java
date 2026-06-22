import java.util.Scanner;

public class C2_BT1 {
    public static void TinhThue(Scanner scan) {
        System.out.print("Nhập số tiền thu nhập (triệu đồng): ");
        double n = scan.nextDouble();

        if (n < 0) {
            System.out.println("Số tiền không hợp lệ!");
            return;
        }

        double thue = 0;

        if (0 <= n && n <= 5) {
            thue = n * 0.05;
        } else if (5 < n && n <= 10) {
            thue = n * 0.10;
        } else if (10 < n && n <= 18) {
            thue = n * 0.15;
        } else if (18 < n && n <= 32) {
            thue = n * 0.20;
        } else if (32 < n && n <= 52) {
            thue = n * 0.25;
        } else if (52 < n && n <= 80) {
            thue = n * 0.30;
        } else {
            thue = n * 0.35;
        }
        System.out.println("Số tiền thuế phải nộp là: " + thue + " triệu đồng");

    }






}
