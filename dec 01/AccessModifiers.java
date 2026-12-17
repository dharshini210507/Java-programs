public class AccessModifiers {
    private int a = 10;
    int b = 20;
    public int c = 30;
    public void display() {
        System.out.println("Private variable: " + a);
        System.out.println("Default variable: " + b);
        System.out.println("Public variable: " + c);
    }
    public static void main(String[] args) {
        AccessModifiers obj = new AccessModifiers();
        obj.display();
    }
}