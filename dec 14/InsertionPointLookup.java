import java.util.Arrays;
public class InsertionPointLookup{
static int findOrInsertionSlot(long[] timestamps,int fromIndex,int toIndex,long targetKey){
int result=Arrays.binarySearch(timestamps,fromIndex,toIndex,targetKey);
return result>=0?result:-result-1;
}
public static void main(String[] args){
long[] a={10,20,30,40,50};
System.out.println(findOrInsertionSlot(a,1,4,35));
}
}