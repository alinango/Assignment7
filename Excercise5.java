
package Assignment7;
import java.util.Scanner;
public class Excercise5 {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s5 = scanner.nextLine();
        System.out.print("Nhap ky tu can dem: ");
        char a = scanner.next().charAt(0);
        int dem = 0;
        for(int i = 0; i < s5.length(); i++){
            if(s5.charAt(i)== a){
                 dem++;
            }
        }
        System.out.println("So lan ky tu xuat hien: " + dem);
    }
    
}
