import java.util.Scanner;
public class SecondLargest{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int[] a=new int[5];
for(int i=0;i<5;i++){
a[i]=sc.nextInt();
}
int largest=Integer.MIN_VALUE;
int second=Integer.MIN_VALUE;
for(int i=0;i<5;i++){
if(a[i]>largest){
second=largest;
largest=a[i];
}
else if(a[i]>second&&a[i]!=largest){
second=a[i];
}
}
if(second==Integer.MIN_VALUE){
System.out.println("No second largest number");
}
else{
System.out.println(second);
}
}
}