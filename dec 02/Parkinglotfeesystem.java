
class Parkinglotfeesystem {
static class Vehicle {
String plate,type,ownerName;
Vehicle(String plate) {
this(plate,"Car");
}
Vehicle(String plate,String type) {
this(plate,type,"Unknown");
}
Vehicle(String plate,String type,String ownerName) {
this.plate=plate;
this.type=type;
this.ownerName=ownerName;
}
Vehicle(Vehicle v) {
this(v.plate,v.type,v.ownerName);
}
}
static class ParkingTicket {
static final int VALET=1;
static final int COVERED=2;
static final int EV_CHARGING=4;
Vehicle v;
int extras;
ParkingTicket(Vehicle v,int extras) {
this.v=new Vehicle(v);
this.extras=extras;
}
long calculateFee(int hours) {
return calculateFee((long)hours*60);
}
long calculateFee(long minutes) {
long rate=v.type.equals("Bike")?100:v.type.equals("Car")?200:300;
long hours=(minutes+59)/60;
long fee=hours*rate;
if((extras&VALET)!=0) fee+=100;
if((extras&COVERED)!=0) fee+=50;
if((extras&EV_CHARGING)!=0) fee+=75;
return fee;
}
long calculateFee(long entry,long exit) {
return calculateFee(exit-entry);
}
long calculateFee(String code,long minutes) {
long fee=calculateFee(minutes);
if(code.equals("DISC10"))
fee=fee*90/100;
return fee;
}
void display(long fee) {
System.out.println("Plate: "+v.plate);
System.out.println("Type: "+v.type);
System.out.println("Owner: "+v.ownerName);
System.out.println("Fee: Rs."+fee);
}
}
public static void main(String[] args) {
Vehicle v1=new Vehicle("TN01","Bike","Arun");
Vehicle v2=new Vehicle("TN02","Car","Priya");
Vehicle v3=new Vehicle("TN03","Truck","Kavin");
Vehicle v4=new Vehicle("TN04","Car","Divya");
Vehicle v5=new Vehicle("TN05","Bike","Ravi");
ParkingTicket p1=new ParkingTicket(v1,0);
ParkingTicket p2=new ParkingTicket(v2,ParkingTicket.VALET);
ParkingTicket p3=new ParkingTicket(v3,ParkingTicket.COVERED);
ParkingTicket p4=new ParkingTicket(v4,ParkingTicket.COVERED|ParkingTicket.VALET);
ParkingTicket p5=new ParkingTicket(v5,ParkingTicket.EV_CHARGING);
p1.display(p1.calculateFee(2));
p2.display(p2.calculateFee(90L));
p3.display(p3.calculateFee(1000L,1180L));
p4.display(p4.calculateFee(3));
p5.display(p5.calculateFee("DISC10",120L));
}
}
