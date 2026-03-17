
// 8. Check Whether an Alphabet is Vowel or Consonant
import java.util.Scanner;

public class vowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char c = Character.toLowerCase(sc.next().charAt(0));
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
            System.out.println("Vowel");
        else
            System.out.println("Consonant");
    }
}
