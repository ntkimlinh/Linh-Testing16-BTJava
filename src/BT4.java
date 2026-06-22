import java.util.Scanner;

public class BT4 {
    public static void DemTu(Scanner scan) {

        System.out.print("Nhập vào một câu: ");
        String n = scan.nextLine();

        int soTu = demSoTu(n);

        System.out.println("Số từ trong chuỗi là: " + soTu);
    }

    public static int demSoTu(String str) {
            if (str == null || str.trim().isEmpty()) {
                return 0;
            }

            // Cắt chuỗi theo các khoảng trắng
            String[] mangTu = str.trim().split("\\s+");
            return mangTu.length;
        }
}
