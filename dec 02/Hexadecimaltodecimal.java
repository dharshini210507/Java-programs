import java.util.Scanner;

public class Hexadecimaltodecimal
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first hexadecimal number: ");
        String a = sc.next();

        System.out.print("Enter second hexadecimal number: ");
        String b = sc.next();

        int n1 = Integer.parseInt(a, 16);
        int n2 = Integer.parseInt(b, 16);

        int sub = n1 - n2;

        System.out.println("Decimal Subtraction = " + sub);
    }
}