import java.util.Scanner;
class BankAccount{
String accountNumber;
String holderName;
double balance;
BankAccount(String accountNumber,String holderName,double balance){
this.accountNumber=accountNumber;
this.holderName=holderName;
this.balance=balance;
}
}
class SavingsAccount extends BankAccount{
double interestRate;
double minimumBalance;
SavingsAccount(BankAccount b,double interestRate,double minimumBalance){
super(b.accountNumber,b.holderName,b.balance);
this.interestRate=interestRate;
this.minimumBalance=minimumBalance;
}
void withdraw(double amount){
if(amount>0 && balance-amount>=minimumBalance){
balance-=amount;
System.out.println("Withdrawal Successful");
}
else{
System.out.println("Withdrawal Rejected");
}
}
void creditInterest(){
balance+=balance*interestRate/100;
}
void display(){
System.out.println("Account Number: "+accountNumber);
System.out.println("Holder Name: "+holderName);
System.out.println("Balance: "+balance);
System.out.println("Interest Rate: "+interestRate);
System.out.println("Minimum Balance: "+minimumBalance);
}
}
public class BankAccountUpgrade{
public static void main(String[] args){
BankAccount b=new BankAccount("12345","Arun",10000);
SavingsAccount s=new SavingsAccount(b,5,2000);
s.withdraw(3000);
s.withdraw(6000);
s.creditInterest();
s.display();
}
}