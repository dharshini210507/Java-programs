
class ImmutableBooking {
private final String guestName;
private final int roomNumber;
private final String[] services;
ImmutableBooking(String guestName,int roomNumber,String[] services) {
this.guestName=guestName;
this.roomNumber=roomNumber;
this.services=services.clone();
}
ImmutableBooking(ImmutableBooking b) {
this(b.guestName,b.roomNumber,b.services);
}
String getGuestName() {
return guestName;
}
int getRoomNumber() {
return roomNumber;
}
String[] getServices() {
return services.clone();
}
void display() {
System.out.println("Guest Name: "+guestName);
System.out.println("Room Number: "+roomNumber);
System.out.print("Services: ");
for(String s:services) {
System.out.print(s+" ");
}
System.out.println();
}
public static void main(String[] args) {
String arr[]={"Spa","Breakfast","WiFi"};
ImmutableBooking b1=new ImmutableBooking("Arun",101,arr);
ImmutableBooking b2=new ImmutableBooking(b1);
arr[0]="Gym";
String temp[]=b1.getServices();
temp[1]="Lunch";
System.out.println("Original Booking:");
b1.display();
System.out.println("Copied Booking:");
b2.display();
}
}
