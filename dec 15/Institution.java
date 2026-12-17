class Institution{
String name;
String location;
Institution(String name,String location){
this.name=name;
this.location=location;
System.out.println("Institution Created");
}
void cleanup(){
System.out.println("Institution Cleaned");
}
}
class College extends Institution{
String university;
int departments;
College(String name,String location,String university,int departments){
super(name,location);
this.university=university;
this.departments=departments;
System.out.println("College Created");
}
void cleanup(){
System.out.println("College Cleaned");
super.cleanup();
}
}
class Department extends College{
String deptName;
String hod;
Department(String name,String location,String university,int departments,String deptName,String hod){
super(name,location,university,departments);
this.deptName=deptName;
this.hod=hod;
System.out.println("Department Created");
}
void display(){
System.out.println("Institution: "+name);
System.out.println("Location: "+location);
System.out.println("University: "+university);
System.out.println("Number of Departments: "+departments);
System.out.println("Department: "+deptName);
System.out.println("HOD: "+hod);
}
void cleanup(){
System.out.println("Department Cleaned");
super.cleanup();
}
}
public class UniversityHierarchy{
public static void main(String[] args){
Department d=new Department("ABC Institution","Coimbatore","Anna University",10,"Information Technology","Dr. Kumar");
d.display();
System.out.println("\nCleanup Started:");
d.cleanup();
}
}