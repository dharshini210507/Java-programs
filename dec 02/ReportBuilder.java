
class ReportBuilder {
String title,author,format,colour;
int pages;
Report(String title) {
this(title,"Unknown");
}
Report(String title,String author) {
this(title,author,1);
}
Report(String title,String author,int pages) {
this(title,author,pages,"PDF");
}
Report(String title,String author,int pages,String format) {
this(title,author,pages,format,"Black");
}
Report(String title,String author,int pages,String format,String colour) {
this.title=title;
this.author=author;
this.pages=pages;
this.format=format;
this.colour=colour;
}
static Report quick(String title) {
return new Report(title);
}
static Report full(String title,String author,int pages) {
return new Report(title,author,pages);
}
static class Builder {
String title,author="Unknown",format="PDF",colour="Black";
int pages=1;
Builder(String title) {
this.title=title;
}
Builder author(String author) {
this.author=author;
return this;
}
Builder pages(int pages) {
this.pages=pages;
return this;
}
Builder format(String format) {
this.format=format;
return this;
}
Builder colour(String colour) {
this.colour=colour;
return this;
}
Report build() {
return new Report(title,author,pages,format,colour);
}
}
void display() {
System.out.println("Title: "+title);
System.out.println("Author: "+author);
System.out.println("Pages: "+pages);
System.out.println("Format: "+format);
System.out.println("Colour: "+colour);
}
public static void main(String[] args) {
Report r1=new Report("Java Report","Arun",10,"PDF","Black");
Report r2=Report.full("Java Report","Arun",10);
Report r3=new Report.Builder("Java Report").author("Arun").pages(10).format("PDF").colour("Black").build();
System.out.println("Telescoping Constructor:");
r1.display();
System.out.println("Static Factory Method:");
r2.display();
System.out.println("Builder Pattern:");
r3.display();
}
}

