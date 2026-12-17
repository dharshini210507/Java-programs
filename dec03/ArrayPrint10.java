import java.util.Scanner;
public class ArrayPrint10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[10];
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Array elements:");
        for (int i = 0; i < 10; i++) {
            System.out.println(a[i]);
        }
    }
}