import java.util.Scanner;
public class SockMerchant{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int[] a=new int[n];
for(int i=0;i<n;i++){
a[i]=sc.nextInt();
}
int pairs=0;
boolean[] used=new boolean[n];
for(int i=0;i<n;i++){
if(!used[i]){
for(int j=i+1;j<n;j++){
if(a[i]==a[j]&&!used[j]){
pairs++;
used[i]=true;
used[j]=true;
break;
}
}
}
}
System.out.println(pairs);
}
}