
class InitializationOrderTracer {
static class Vehicle {
static {
System.out.println("Vehicle Static Block");
}
{
System.out.println("Vehicle Instance Block");
}
Vehicle(String name) {
System.out.println("Vehicle Constructor");
describe();
}
void describe() {
System.out.println("Vehicle Description");
}
}
static class Car extends Vehicle {
static {
System.out.println("Car Static Block");
}
int doors=4;
{
System.out.println("Car Instance Block");
}
Car() {
this(4);
System.out.println("Car No-arg Constructor");
}
Car(int doors) {
super("Generic");
this.doors=doors;
System.out.println("Car Parameterized Constructor");
}
void describe() {
System.out.println("Car Doors: "+doors);
}
}
public static void main(String[] args) {
System.out.println("First Object:");
new Car();
System.out.println("Second Object:");
new Car();
}
}
