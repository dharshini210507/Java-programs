import java.util.*;
public class ShiftRosterGuardrail{
static List<String> resetShiftRoster(String[] roster,String defaultRole){
Arrays.fill(roster,defaultRole);
return Arrays.asList(roster);
}
public static void main(String[] args){
String[] roster={"ADMIN","USER","GUEST"};
List<String> list=resetShiftRoster(roster,"OPEN");
list.set(0,"MANAGER");
System.out.println(Arrays.toString(roster));
try{
list.add("NEW");
}catch(UnsupportedOperationException e){
System.out.println("Not Allowed");
}
}
}