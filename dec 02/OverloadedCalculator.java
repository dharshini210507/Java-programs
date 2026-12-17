
class OverloadedCalculator {
int add(int a,int b) {
return a+b;
}
double add(double a,double b) {
return a+b;
}
double add(int a,double b) {
return a+b;
}
int add(int a,int b,int c) {
return a+b+c;
}
int add(int... numbers) {
int sum=0;
for(int n:numbers) {
sum=sum+n;
}
return sum;
}
double area(double radius) {
return 3.14*radius*radius;
}
double area(double length,double width) {
return length*width;
}
double area(double base,double height,boolean triangle) {
return 0.5*base*height;
}
public static void main(String[] args) {
OverloadedCalculator c=new OverloadedCalculator();
System.out.println("Addition of two integers: "+c.add(10,20));
System.out.println("Addition of two doubles: "+c.add(10.5,20.5));
System.out.println("Addition of int and double: "+c.add(10,20.5));
System.out.println("Addition of three values: "+c.add(10,20,30));
System.out.println("Addition using varargs: "+c.add(10,20,30,40,50));
System.out.println("Area of Circle: "+c.area(5));
System.out.println("Area of Rectangle: "+c.area(10,5));
System.out.println("Area of Triangle: "+c.area(10,5,true));
}
}
