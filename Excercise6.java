package Assignment7;

import java.util.Scanner;

public class Excercise6 {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s6 = scanner.nextLine();
        System.out.print("Nhap tu can thay the: ");
        String ss6 = scanner.nextLine();
        System.out.print("Nhap tu thay the: ");
        String sss6 = scanner.nextLine();
        String chuoiMoi = s6.replace(ss6, sss6);
        System.out.println("Chuoi moi: " + chuoiMoi);
    }

}
