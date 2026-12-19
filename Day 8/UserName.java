import java.util.Scanner;
import java.util.Random;
public class UserName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        System.out.print("Enter your full name: ");
        String name = sc.nextLine();
        String words[] = name.split(" ");
        int num = 1000 + r.nextInt(1000);
        String username = words[0].toLowerCase()
                         + words[1].toLowerCase()
                         + num;
        System.out.println("Generated Username: " + username);
    }
}