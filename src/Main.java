//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
public class Main {
    public static void TongChan(Scanner scan) {
        BT3.TongChan(scan);
    }
    public static void DemTu(Scanner scan) {
        BT4.DemTu(scan);
    }
    public static void InChuCai(Scanner scan) {
        BT5.InChuCai(scan);
    }
    public static void TinhThue(Scanner scan) {
        C2_BT1.TinhThue(scan);
    }
    public static void DoiXung(Scanner scan) {
        C2_BT2.DoiXung(scan);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("MỨC ĐỒ 1:");
        System.out.println("Bài tập 3: Tính tổng số chẵn, n là số nguyên dương" );
        TongChan(scan);

        System.out.println("===================================================");
        System.out.println("Bài tập 4: Đếm số từ trong 1 chuỗi");
        scan.nextLine();
        DemTu(scan);

        System.out.println("===================================================");
        System.out.println("Bài tập 5: In chữ cái đầu của mỗi từ");
        InChuCai(scan);

        System.out.println("================================================");
        System.out.println("MỨC ĐỘ 2:");
        System.out.println("Bài tập 1: Tính thuế thu phập cá nhân dựa trên thu nhập hằng năm của mỗi người ");
        TinhThue(scan);

        System.out.println("===============================================");
        System.out.println("Bài tập 2: Kiểm tra chuỗi đối xứng");
        scan.nextLine();
        DoiXung(scan);


    }

}