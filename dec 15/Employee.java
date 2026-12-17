import java.util.Scanner;
class Employee{
int id;
String name;
double basicSalary;
Employee(){
id=0;
name="Not Assigned";
basicSalary=0;
}
Employee(int id,String name,double basicSalary){
this.id=id;
this.name=name;
this.basicSalary=basicSalary;
}
void display(){
System.out.println("ID: "+id);
System.out.println("Name: "+name);
System.out.println("Basic Salary: "+basicSalary);
}
}
class Manager extends Employee{
double bonusPercentage;
int teamSize;
Manager(){
super();
bonusPercentage=0;
teamSize=0;
}
Manager(int id,String name,double basicSalary,double bonusPercentage,int teamSize){
super(id,name,basicSalary);
this.bonusPercentage=bonusPercentage;
this.teamSize=teamSize;
}
void display(){
super.display();
System.out.println("Bonus Percentage: "+bonusPercentage);
System.out.println("Team Size: "+teamSize);
System.out.println("Total Salary: "+(basicSalary+basicSalary*bonusPercentage/100));
}
}
public class EmployeePayroll{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
Manager m1=new Manager(101,"Arun",30000,10,5);
Manager m2=new Manager();
System.out.println("Manager with Full Details:");
m1.display();
System.out.println("\nManager with Default Details:");
m2.display();
}
}