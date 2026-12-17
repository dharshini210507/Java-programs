
class OverloadingMeetsInheritance {
static class Shape {
void draw() {
System.out.println("Drawing Shape");
}
}
static class Circle extends Shape {
void draw() {
System.out.println("Drawing Circle");
}
}
static class Square extends Shape {
void draw() {
System.out.println("Drawing Square");
}
}
static class Renderer {
void draw(Shape s) {
System.out.println("Shape Method");
}
void draw(Circle c) {
System.out.println("Circle Method");
}
void draw(Square s) {
System.out.println("Square Method");
}
}
public static void main(String[] args) {
Renderer r=new Renderer();
Shape s1=new Circle();
Shape s2=new Square();
System.out.println("Overloading:");
r.draw(s1);
r.draw(s2);
System.out.println("Overriding:");
s1.draw();
s2.draw();
}
}
