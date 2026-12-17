class Person{
String name;
int age;
Person(String name,int age){
this.name=name;
this.age=age;
}
void display(){
System.out.println("Name: "+name);
System.out.println("Age: "+age);
}
}
class Student extends Person{
int rollNumber;
String department;
Student(String name,int age,int rollNumber,String department){
super(name,age);
this.rollNumber=rollNumber;
this.department=department;
}
void display(){
super.display();
System.out.println("Roll Number: "+rollNumber);
System.out.println("Department: "+department);
}
}
class GraduateStudent extends Student{
double cgpa;
String thesisTitle;
GraduateStudent(String name,int age,int rollNumber,String department,double cgpa,String thesisTitle){
super(name,age,rollNumber,department);
this.cgpa=cgpa;
this.thesisTitle=thesisTitle;
}
void display(){
super.display();
System.out.println("CGPA: "+cgpa);
System.out.println("Thesis Title: "+thesisTitle);
if(cgpa>=8.5){
System.out.println("Result: Distinction");
}
else if(cgpa>=7){
System.out.println("Result: First Class");
}
else{
System.out.println("Result: Pass");
}
}
}
public class StudentResultSystem{
public static void main(String[] args){
GraduateStudent s1=new GraduateStudent("Arun",22,101,"IT",9.0,"Artificial Intelligence");
GraduateStudent s2=new GraduateStudent("Priya",23,102,"CSE",7.5,"Machine Learning");
GraduateStudent s3=new GraduateStudent("Ravi",22,103,"ECE",6.5,"Internet of Things");
s1.display();
System.out.println();
s2.display();
System.out.println();
s3.display();
}
}