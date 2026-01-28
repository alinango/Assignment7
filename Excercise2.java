package Assignment7;

import java.util.Scanner;

public class Excercise2 {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s2 = scanner.nextLine().trim();
        String[] words = s2.split(" ");
        System.out.println("So tu: " + words.length);
    }

}
