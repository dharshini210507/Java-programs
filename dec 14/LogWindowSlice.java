import java.util.Arrays;
public class LogWindowSlice{
static double[] extractWindow(double[] samples,int start,int end){
if(start<0||start>end)throw new IllegalArgumentException();
return Arrays.copyOfRange(samples,start,end);
}
public static void main(String[] args){
double[] a={10,20,30,40};
System.out.println(Arrays.toString(extractWindow(a,1,6)));
}
}