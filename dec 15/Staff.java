class Staff{
int id;
String name;
double salary;
Staff(int id,String name,double salary){
this.id=id;
this.name=name;
this.salary=salary;
}
double calculatePay(){
return salary;
}
void display(){
System.out.println("ID: "+id);
System.out.println("Name: "+name);
System.out.println("Salary: "+calculatePay());
}
}
class Doctor extends Staff{
String specialization;
double consultationFee;
int patients;
Doctor(int id,String name,double salary,String specialization,double consultationFee,int patients){
super(id,name,salary);
this.specialization=specialization;
this.consultationFee=consultationFee;
this.patients=patients;
}
double calculatePay(){
return salary+consultationFee*patients;
}
void display(){
super.display();
System.out.println("Specialization: "+specialization);
System.out.println("Consultation Fee: "+consultationFee);
}
}
class Nurse extends Staff{
String shift;
int wardNumber;
Nurse(int id,String name,double salary,String shift,int wardNumber){
super(id,name,salary);
this.shift=shift;
this.wardNumber=wardNumber;
}
double calculatePay(){
if(shift.equalsIgnoreCase("Night")){
return salary+1000;
}
return salary;
}
void display(){
super.display();
System.out.println("Shift: "+shift);
System.out.println("Ward Number: "+wardNumber);
}
}
class Technician extends Staff{
String labName;
int certifications;
Technician(int id,String name,double salary,String labName,int certifications){
super(id,name,salary);
this.labName=labName;
this.certifications=certifications;
}
double calculatePay(){
return salary+certifications*500;
}
void display(){
super.display();
System.out.println("Lab Name: "+labName);
System.out.println("Certifications: "+certifications);
}
}
public class HospitalStaffManagement{
public static void main(String[] args){
Staff[] staff={
new Doctor(101,"Arun",30000,"Cardiology",500,10),
new Nurse(102,"Priya",20000,"Night",2),
new Technician(103,"Ravi",25000,"Blood Lab",3)
};
for(Staff s:staff){
s.display();
System.out.println();
}
}
}