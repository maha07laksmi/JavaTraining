import java.util.Scanner;
public class Task {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[10];
        System.out.println("Enter 5 sub marks:");
        for(int i=0; i<5; i++){
            a[i] = sc.nextInt();
        }
        System.out.println("How many subjects to be inserted:");
        int n = sc.nextInt();
        System.out.println("Enter new sub marks:");
        for(int i =0; i<n; i++){
            a[5+i] = sc.nextInt();
        }
        System.out.print("All sub marks:");
        for(int i =0; i<5+n; i++){
            System.out.print(a[i] + " , ");
        }
    }
}

