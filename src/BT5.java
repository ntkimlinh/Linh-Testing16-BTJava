import java.util.Scanner;

public class BT5 {
    public static void InChuCai(Scanner scan) {

        System.out.print("Nhập một chuỗi từ: ");
        String n = scan.nextLine();

        String[] mangTu = n.trim().split("\\s+");

        System.out.print("Các chữ cái đầu tiên của mỗi từ: ");
        for (String tu : mangTu) {
            if (!tu.isEmpty()) {
                System.out.print(tu.charAt(0) + " ");
            }
        }
        System.out.println();
    }
}
