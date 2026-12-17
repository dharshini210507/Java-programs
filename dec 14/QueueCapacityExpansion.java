import java.util.Arrays;
public class QueueCapacityExpansion{
static String[] growQueue(String[] current,int newCapacity){
if(newCapacity<current.length)throw new IllegalArgumentException();
return Arrays.copyOf(current,newCapacity);
}
public static void main(String[] args){
String[] a={"A","B","C"};
System.out.println(Arrays.toString(growQueue(a,6)));
}
}