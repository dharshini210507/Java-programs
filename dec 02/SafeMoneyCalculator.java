
class SafeMoneyCalculator {
static long toPaise(String rupees) {
String parts[]=rupees.split("\\.");
long r=Long.parseLong(parts[0]);
long p=parts.length>1?Long.parseLong((parts[1]+"00").substring(0,2)):0;
return r*100+p;
}
static long applyDiscount(long paise,int percent) {
return (paise*(100-percent)+50)/100;
}
static long addGst(long paise,int rate) {
return (paise*(100+rate)+50)/100;
}
static String format(long paise) {
return "Rs. "+(paise/100)+"."+(paise%100<10?"0":"")+(paise%100);
}
public static void main(String[] args) {
long a=toPaise("0.10");
long b=toPaise("0.20");
System.out.println("0.1 + 0.2 = "+format(a+b));
long i1=toPaise("100.00");
long i2=toPaise("200.00");
long i3=toPaise("300.00");
long total=i1+i2+i3;
long discount=applyDiscount(total,12);
long gst=addGst(discount,18);
System.out.println("Total: "+format(total));
System.out.println("After Discount: "+format(discount));
System.out.println("Final Bill with GST: "+format(gst));
}
}
