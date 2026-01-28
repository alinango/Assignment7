package Assignment7;

import java.util.Scanner;

public class Excercise4 {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s4 = scanner.nextLine();
        String[] words = s4.split(" ");
        String result = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > 0) {
                result += words[i] + " ";
            }
        }
        System.out.println("Chuoi sau khi xoa khoang trang: " + result.trim());
    }

}
