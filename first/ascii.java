
// 4. Find ASCII Value of a Character
import java.util.Scanner;

public class ascii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char c = sc.next().charAt(0);
        System.out.println("ASCII value of " + c + " = " + (int) c);
    }
}
