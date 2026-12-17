
class ConfigurableReportBuilder {
String title,author,format,colour;
int pages;
ConfigurableReportBuilder(String title) {
this(title,"Unknown");
}
ConfigurableReportBuilder(String title,String author) {
this(title,author,1);
}
ConfigurableReportBuilder(String title,String author,int pages) {
this(title,author,pages,"PDF");
}
ConfigurableReportBuilder(String title,String author,int pages,String format) {
this(title,author,pages,format,"Black");
}
ConfigurableReportBuilder(String title,String author,int pages,String format,String colour) {
this.title=title;
this.author=author;
this.pages=pages;
this.format=format;
this.colour=colour;
}
static ConfigurableReportBuilder quick(String title) {
return new ConfigurableReportBuilder(title);
}
static ConfigurableReportBuilder full(String title,String author,int pages) {
return new ConfigurableReportBuilder(title,author,pages);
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
ConfigurableReportBuilder build() {
return new ConfigurableReportBuilder(title,author,pages,format,colour);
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
ConfigurableReportBuilder r1=new ConfigurableReportBuilder("Java Report","Arun",10,"PDF","Black");
ConfigurableReportBuilder r2=ConfigurableReportBuilder.full("Java Report","Arun",10);
ConfigurableReportBuilder r3=new Builder("Java Report").author("Arun").pages(10).format("PDF").colour("Black").build();
System.out.println("Telescoping Constructor:");
r1.display();
System.out.println("Static Factory Method:");
r2.display();
System.out.println("Builder Pattern:");
r3.display();
}
}
