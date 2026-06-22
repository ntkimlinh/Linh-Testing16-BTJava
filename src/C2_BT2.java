import java.util.Scanner;
public class C2_BT2 {
    public static void DoiXung(Scanner scan) {

        System.out.print("Nhập vào một chuỗi: ");
        String n= scan.nextLine();

        String chuoiDaoNguoc = new StringBuilder(n).reverse().toString();
        //StringBuilder để lật chuỗi lại

        // So sánh chuỗi ban đầu và chuỗi đảo ngược
        if (n.equals(chuoiDaoNguoc)) {
            System.out.println("Đây là chuỗi đối xứng!");
        } else {
            System.out.println("Đây KHÔNG PHẢI là chuỗi đối xứng.");
        }

    }
}


