
// 12. Remove All Whitespaces from a String
import java.util.Scanner;

public class removespace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        String result = str.replaceAll("\\s", "");
        System.out.println("After removing spaces : " + result);
    }
}