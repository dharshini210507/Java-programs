class LibraryItem{
int id;
String title;
int year;
static int count=0;
LibraryItem(){
this(0,"Not Assigned",0);
}
LibraryItem(int id,String title,int year){
this.id=id;
this.title=title;
this.year=year;
count++;
}
LibraryItem(LibraryItem item){
this(item.id,item.title,item.year);
}
void display(){
System.out.println("ID: "+id);
System.out.println("Title: "+title);
System.out.println("Year: "+year);
}
double lateFee(int days){
return 0;
}
}
class Book extends LibraryItem{
String author;
int pages;
Book(){
super();
author="Unknown";
pages=0;
}
Book(int id,String title,int year,String author,int pages){
super(id,title,year);
this.author=author;
this.pages=pages;
}
Book(Book b){
super(b);
author=b.author;
pages=b.pages;
}
void display(){
super.display();
System.out.println("Author: "+author);
System.out.println("Pages: "+pages);
}
double lateFee(int days){
return days*2;
}
}
class ReferenceBook extends Book{
int edition;
boolean isRestricted;
ReferenceBook(int id,String title,int year,String author,int pages,int edition,boolean isRestricted){
super(id,title,year,author,pages);
this.edition=edition;
this.isRestricted=isRestricted;
}
void display(){
super.display();
System.out.println("Edition: "+edition);
System.out.println("Restricted: "+isRestricted);
}
double lateFee(int days){
return 0;
}
}
class Magazine extends LibraryItem{
int issueNumber;
String publisher;
Magazine(){
super();
issueNumber=0;
publisher="Unknown";
}
Magazine(int id,String title,int year,int issueNumber,String publisher){
super(id,title,year);
this.issueNumber=issueNumber;
this.publisher=publisher;
}
Magazine(Magazine m){
super(m);
issueNumber=m.issueNumber;
publisher=m.publisher;
}
void display(){
super.display();
System.out.println("Issue Number: "+issueNumber);
System.out.println("Publisher: "+publisher);
}
double lateFee(int days){
return days;
}
}
public class LibraryManagement{
public static void main(String[] args){
LibraryItem[] items={
new Book(101,"Java",2025,"James",300),
new ReferenceBook(102,"AI",2024,"John",400,2,true),
new Magazine(103,"Technology",2026,5,"ABC"),
new Book(),
new Magazine()
};
for(LibraryItem item:items){
item.display();
System.out.println("Late Fee: Rs."+item.lateFee(5));
System.out.println();
}
System.out.println("Total Items Created: "+LibraryItem.count);
}
}