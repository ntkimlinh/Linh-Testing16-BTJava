
import java.util.Scanner;

public class BT3 {
    public static void TongChan(Scanner scan) {

        System.out.print("Nhập hàm n một số nguyên dương: ");
        int n = scan.nextInt();

        if (n < 0 ) {
            System.out.println("Vui lòng nhập một số nguyên dương!");
        }else {
            int tongchan = 0;
            for (int i = 0; i <= n; i++) {
                if (i % 2 == 0) {
                    tongchan +=i;
                }
            }
            System.out.println("Tổng các số chẵn từ 0 đến " + n + " là: " + tongchan);
        }


    }
}
