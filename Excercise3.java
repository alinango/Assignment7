package Assignment7;

import java.util.Scanner;

public class Excercise3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s3 = scanner.nextLine();
        String reverse = "";
        for (int i = s3.length() - 1; i >= 0; i--) {
            reverse += s3.charAt(i);
        }
        System.out.println("Chuoi dao nguoc: " + reverse);
    }

}
