import java.util.Scanner;
public class Lcm {
    public static void main(String[] args) {
        int a = 10, b = 22;
        int max = Math.max(a, b);

        for (int i = max; ; i++) {
            if (i % a == 0 && i % b == 0) {
                System.out.println("LCM = " + i);
                break;
            }
        }
    }
}