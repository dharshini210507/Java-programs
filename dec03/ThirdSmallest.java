import java.util.Scanner;
import java.util.Arrays;
public class ThirdSmallest{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int[] a=new int[5];
for(int i=0;i<5;i++){
a[i]=sc.nextInt();
}
Arrays.sort(a);
System.out.println(a[2]);
}
}