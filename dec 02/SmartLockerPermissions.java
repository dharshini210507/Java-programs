
class  {
static final int ENTER=1;
static final int LOCK=2;
static final int GUEST=4;
static final int FREEZE=8;
static int grant(int current,int flag) {
return current|flag;
}
static int revoke(int current,int flag) {
return current&~flag;
}
static boolean has(int current,int flag) {
return (current&flag)==flag;
}
static int toggle(int current,int flag) {
return current^flag;
}
static String describe(int current) {
String s="";
if(has(current,ENTER)) s+="ENTER|";
if(has(current,LOCK)) s+="LOCK|";
if(has(current,GUEST)) s+="GUEST|";
if(has(current,FREEZE)) s+="FREEZE|";
if(s.equals("")) return "NONE";
return s.substring(0,s.length()-1);
}
public static void main(String[] args) {
int p=0;
p=grant(p,ENTER);
p=grant(p,GUEST);
System.out.println(describe(p));
p=toggle(p,LOCK);
System.out.println(describe(p));
p=revoke(p,ENTER);
System.out.println(describe(p));
}
}
