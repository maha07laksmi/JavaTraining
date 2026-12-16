import java.util.Scanner;
public class Calculator {
    static int add(int a, int b) {
        return a + b;
    }
    static int add(int a, int b, int c) {
        return a + b + c;
    }
    static int sub(int a, int b) {
        return a - b;
    }
    static int mul(int a, int b) {
        return a * b;
    }
    static int div(int a, int b) {
        return a / b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a:");
        int a = sc.nextInt();
        System.out.println("Enter b:");
        int b = sc.nextInt();
        System.out.println("Enter c:");
        int c = sc.nextInt();
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Addition of 2 numbers = " + add(a, b));
                System.out.println("Addition of 3 numbers = " + add(a, b, c));
                break;
            case 2:
                System.out.println("Subtraction = " + sub(a, b));
                break;
            case 3:
                System.out.println("Multiplication = " + mul(a, b));
                break;
            case 4:
                    System.out.println("Division = " + div(a, b));
                break;
            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}