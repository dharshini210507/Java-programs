
class TypePromotionLab {
static void show(int x) {
System.out.println("Type: int");
}
static void show(float x) {
System.out.println("Type: float");
}
static void show(double x) {
System.out.println("Type: double");
}
public static void main(String[] args) {
byte a=10,b=20;
Object r1=a+b;
System.out.println("Byte + Byte: "+r1);
show(a+b);
char c='A';
int n=10;
Object r2=c+n;
System.out.println("Char + Int: "+r2);
show(c+n);
int x=5;
x*=2.5;
System.out.println("Compound Assignment: "+x);
System.out.println("Type: int");
int p=10,q=3;
System.out.println("Integer Division: "+(p/q));
double d=10.0/3;
System.out.println("Floating Division: "+d);
int num=16777217;
float f=num;
System.out.println("Original Int: "+num);
System.out.println("Float Value: "+f);
System.out.println("Actual Float Type: "+((Object)f).getClass().getSimpleName());
}
}
