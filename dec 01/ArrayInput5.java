import java.util.Scanner;
public class ArrayInput5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[10];
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Entered numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.println(a[i]);
        }
    }
}