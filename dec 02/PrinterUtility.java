
class PrinterUtility {
void print(int x) {
System.out.println("Integer: "+x);
}
void print(long x) {
System.out.println("Long: "+x);
}
void print(double x) {
System.out.println("Double: "+x);
}
void print(char x) {
System.out.println("Character: "+x);
}
void print(String x) {
System.out.println("String: "+x);
}
void print(int[] x) {
System.out.print("Integer Array: ");
for(int n:x)
System.out.print(n+" ");
System.out.println();
}
void print(Object x) {
System.out.println("Object: "+x);
}
void print(String... x) {
System.out.print("String Varargs: ");
for(String s:x)
System.out.print(s+" ");
System.out.println();
}
public static void main(String[] args) {
PrinterUtility p=new PrinterUtility();
p.print(10);
p.print(100L);
p.print(10.5);
p.print('A');
p.print("Hello");
p.print(new int[]{10,20,30});
p.print((Object)"Java");
short s=10;
byte b=20;
float f=10.5f;
p.print(s);
p.print(b);
p.print(f);
Integer i=100;
Character c='B';
p.print(i);
p.print(c);
p.print((String)null);
p.print("a","b");
p.print(new String[]{"a","b"});
}
}
