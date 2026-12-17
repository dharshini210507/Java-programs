import java.util.Scanner;

public class Noargument
{
    int x, n;

    Student()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x value: ");
        x = sc.nextInt();

        System.out.print("Enter n value: ");
        n = sc.nextInt();

        int result = 1;

        for(int i = 1; i <= n; i++)
        {
            result = result * x;
            System.out.print(result + " ");
        }
    }

    public static void main(String[] args)
    {
        Student s = new Student();
    }
}