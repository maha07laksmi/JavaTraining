import java.util.Scanner;
public class CheckCharacter {
    public static void main(String[] args) {
        String str;
        char ch;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        str = sc.nextLine();
        System.out.print("Enter a character: ");
        ch = sc.next().charAt(0);
        boolean found = false;
        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == ch) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Character Found");
        } else {
            System.out.println("Character Not Found");
        }
    }
}
