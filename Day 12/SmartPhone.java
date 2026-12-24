import java.util.Scanner;
class Smartphone {
    String brand;
    String model;
    double price;
    int battery;
    Smartphone(String brand, String model, double price, int battery) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.battery = battery;
    }
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Battery: " + battery + " mAh");
    }
    void features() {
        System.out.println("Basic Smartphone Features");
    }
}
class Samsung extends Smartphone {
    Samsung() {
        super("Samsung", "Galaxy S25", 75000, 5000);
    }
    @Override
    void features() {
        System.out.println("Feature: AMOLED Display");
        System.out.println("Camera: 50 MP");
        System.out.println("Security: Knox Security");
    }
}
class iPhone extends Smartphone {
    iPhone() {
        super("Apple", "iPhone 17", 80000, 4000);
    }
    @Override
    void features() {
        System.out.println("Feature: Super Retina Display");
        System.out.println("Camera: 48 MP");
        System.out.println("Security: Face ID");
    }
}
class OnePlus extends Smartphone {
    OnePlus() {
        super("OnePlus", "OnePlus 15", 65000, 6000);
    }
    @Override
    void features() {
        System.out.println("Feature: AMOLED Display");
        System.out.println("Camera: 50 MP");
        System.out.println("Security: Fingerprint");
    }
}
public class SmartPhone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Smartphone phone;
        System.out.println("1. Samsung");
        System.out.println("2. iPhone");
        System.out.println("3. OnePlus");
        System.out.print("Choose your Smartphone: ");
        int choice = sc.nextInt();
        if (choice == 1) {
            phone = new Samsung();
        }
        else if (choice == 2) {
            phone = new iPhone();
        }
        else if (choice == 3) {
            phone = new OnePlus();
        }
        else {
            System.out.println("Invalid Choice");
            return;
        }
        System.out.println("\n--- Smartphone Details ---");
        phone.displayDetails();
        System.out.println("\n--- Smartphone Features ---");
        phone.features();
    }
}
