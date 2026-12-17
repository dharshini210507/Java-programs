import java.util.Arrays;
public class NestedGridIntegrity{
static boolean areSheetsEqual(Object[][] a,Object[][] b){
return Arrays.deepEquals(a,b);
}
static int sheetDigest(Object[][] grid){
return Arrays.deepHashCode(grid);
}
public static void main(String[] args){
Object[][] a={{"A",10},{20.5,new Object[]{"B",30}}};
Object[][] b={{"A",10},{20.5,new Object[]{"B",30}}};
System.out.println(areSheetsEqual(a,b));
System.out.println(sheetDigest(a)==sheetDigest(b));
}
}