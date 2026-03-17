
// 1. Print an Integer (Entered by the User)
import java.util.Scanner;

public class integer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer: ");
        int num = sc.nextInt();
        System.out.println("You entered: " + num);
    }
}