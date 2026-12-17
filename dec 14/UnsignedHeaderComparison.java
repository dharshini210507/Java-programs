import java.util.Arrays;
public class UnsignedHeaderComparison{
static int compareUnsignedHeaders(byte[] left,byte[] right){
return Arrays.compareUnsigned(left,right);
}
public static void main(String[] args){
System.out.println(compareUnsignedHeaders(new byte[]{(byte)200},new byte[]{50})>0);
System.out.println(compareUnsignedHeaders(new byte[]{(byte)200},new byte[]{127})>0);
}
}