import java.util.Arrays;
public class DailyBalanceCalculator{
static double[] computeDailyBalances(double initialCapital,double[] factors){
double[] balance=factors.clone();
Arrays.parallelPrefix(balance,(a,b)->a*b);
Arrays.setAll(balance,i->balance[i]*initialCapital);
Arrays.stream(balance).forEach(System.out::println);
return balance;
}
public static void main(String[] args){
double[] f={1.01,0.99,1.02};
computeDailyBalances(1000,f);
}
}