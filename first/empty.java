
// 14. Check if a String is Empty or Null
import java.util.Scanner;

public class empty {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        if (str == null || str.isEmpty())
            System.out.println("String is null or empty");
        else
            System.out.println("String is:" + str);
    }
}