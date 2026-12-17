class Vehicle{
String registrationNumber;
String brand;
double rentPerDay;
Vehicle(){
System.out.println("Vehicle Default Constructor");
registrationNumber="Not Assigned";
brand="Unknown";
rentPerDay=0;
}
Vehicle(String registrationNumber,String brand,double rentPerDay){
System.out.println("Vehicle Parameterized Constructor");
this.registrationNumber=registrationNumber;
this.brand=brand;
this.rentPerDay=rentPerDay;
}
Vehicle(Vehicle v){
System.out.println("Vehicle Copy Constructor");
registrationNumber=v.registrationNumber;
brand=v.brand;
rentPerDay=v.rentPerDay;
}
}
class Car extends Vehicle{
int seats;
boolean ac;
Car(){
super();
System.out.println("Car Default Constructor");
}
Car(String registrationNumber,String brand,double rentPerDay,int seats,boolean ac){
super(registrationNumber,brand,rentPerDay);
System.out.println("Car Parameterized Constructor");
this.seats=seats;
this.ac=ac;
}
Car(Car c){
super(c);
System.out.println("Car Copy Constructor");
seats=c.seats;
ac=c.ac;
}
double calculateRent(int days){
double rent=rentPerDay*days;
if(ac){
rent+=rent*0.10;
}
return rent;
}
void display(int days){
System.out.println("Registration: "+registrationNumber);
System.out.println("Brand: "+brand);
System.out.println("Seats: "+seats);
System.out.println("AC: "+ac);
System.out.println("Total Rent: "+calculateRent(days));
}
}
public class VehicleRental{
public static void main(String[] args){
Car c1=new Car("TN01AB1234","Toyota",2000,5,true);
Car c2=new Car();
Car c3=new Car(c1);
System.out.println("\nCar Details:");
c1.display(3);
System.out.println("\nCopied Car Details:");
c3.display(2);
}
}