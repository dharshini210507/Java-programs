
class LibraryFineCalculator {
static class Book {
String title,author;
Book(String title) {
this(title,"Unknown");
}
Book(String title,String author) {
this.title=title;
this.author=author;
}
}
static class Member {
String name;
Member(String name) {
this.name=name;
}
void borrow(Book b) {
System.out.println(name+" borrowed "+b.title);
}
void borrow(Book b,int days) {
System.out.println(name+" borrowed "+b.title+" for "+days+" days");
}
void borrow(Book... books) {
for(Book b:books) {
System.out.println(name+" borrowed "+b.title);
}
}
int calculateFine(int days) {
return days>7?(days-7)*5:0;
}
long calculateFine(long milliseconds) {
long days=milliseconds/86400000L;
return days>7?(days-7)*5:0;
}
int calculateFine(int days,boolean isPremiumMember) {
int fine=calculateFine(days);
return isPremiumMember?fine/2:fine;
}
}
public static void main(String[] args) {
Member m=new Member("Arun");
Book b1=new Book("Java","James");
Book b2=new Book("Python");
Book b3=new Book("C Programming","Dennis");
m.borrow(b1);
m.borrow(b2,10);
m.borrow(b1,b2,b3);
short days=10;
long time=864000000L;
System.out.println("Fine: Rs."+m.calculateFine(days));
System.out.println("Fine using milliseconds: Rs."+m.calculateFine(time));
System.out.println("Premium Fine: Rs."+m.calculateFine(10,true));
}
}
