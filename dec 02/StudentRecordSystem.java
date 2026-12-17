
class StudentRecordSystem {
int rollNo;
String name,course,email;
double fees;
StudentRecordSystem(int rollNo,String name) {
this(rollNo,name,"General");
}
StudentRecordSystem(int rollNo,String name,String course) {
this(rollNo,name,course,50000.0);
}
StudentRecordSystem(int rollNo,String name,String course,double fees) {
this(rollNo,name,course,fees,name.toLowerCase().replace(" ","")+"@college.com");
}
StudentRecordSystem(int rollNo,String name,String course,double fees,String email) {
this.rollNo=rollNo;
this.name=name;
this.course=course;
this.fees=fees;
this.email=email;
}
StudentRecordSystem(StudentRecordSystem s) {
this(s.rollNo,s.name,s.course,s.fees,s.email);
}
void display() {
System.out.println("Roll No: "+rollNo);
System.out.println("Name: "+name);
System.out.println("Course: "+course);
System.out.println("Fees: "+fees);
System.out.println("Email: "+email);
}
public static void main(String[] args) {
StudentRecordSystem s1=new StudentRecordSystem(101,"Arun");
StudentRecordSystem s2=new StudentRecordSystem(102,"Priya","Java");
StudentRecordSystem s3=new StudentRecordSystem(103,"Kavin","Python",60000);
StudentRecordSystem s4=new StudentRecordSystem(104,"Divya","CSE",70000,"divya@gmail.com");
StudentRecordSystem s5=new StudentRecordSystem(s4);
System.out.println("Student 1:");
s1.display();
System.out.println("Student 2:");
s2.display();
System.out.println("Student 3:");
s3.display();
System.out.println("Student 4:");
s4.display();
System.out.println("Student 5:");
s5.display();
s4.name="Divya Kumar";
s4.fees=80000;
System.out.println("After changing original:");
s4.display();
System.out.println("Copied student:");
s5.display();
}
}
