import java.util.Arrays;
public class FirstDivergentByte{
static int firstDiffIndex(byte[] primary,byte[] replica){
return Arrays.mismatch(primary,replica);
}
public static void main(String[] args){
byte[] a={1,2,3};
byte[] b={1,5,3};
System.out.println(firstDiffIndex(a,b));
}
}