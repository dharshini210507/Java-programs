import java.util.Scanner;

public class BinarytoOctal
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        int n1 = Integer.parseInt(a, 2);
        int n2 = Integer.parseInt(b, 2);

        int sum = n1 + n2;

        String octal = Integer.toOctalString(sum);

        System.out.println("Octal Addition = " + octal);
    }
}