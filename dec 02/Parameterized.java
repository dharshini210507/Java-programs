public class Parameterized
{
    Student(int x, int n)
    {
        double sum = 1.0;

        for(int i = 1; i <= n; i++)
        {
            sum = sum + (1.0 / Math.pow(x, i));
        }

        System.out.println("Sum = " + sum);
    }

    public static void main(String[] args)
    {
        Student s = new Student(2, 4);
    }
}