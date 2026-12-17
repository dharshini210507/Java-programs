
class BankingTransactions {
int accNo;
double balance;
String log="";
BankingTransactions(int accNo,double balance) {
this.accNo=accNo;
this.balance=balance;
}
void transfer(double amount,BankingTransactions to) {
transfer(amount,to,"Normal Transfer");
}
void transfer(double amount,BankingTransactions to,String remark) {
if(amount>0&&balance>=amount) {
balance-=amount;
to.balance+=amount;
log+="Transferred "+amount+" to "+to.accNo+" - "+remark+"\n";
System.out.println("Transfer Successful");
}
else {
System.out.println("Insufficient Balance");
}
}
void transfer(double amount,BankingTransactions to,boolean notifyBySms) {
transfer(amount,to,"SMS Notification: "+notifyBySms);
}
void transfer(BankingTransactions to,double amount) {
transfer(amount,to);
}
void display() {
System.out.println("Account No: "+accNo);
System.out.println("Balance: "+balance);
System.out.println("Transaction Log:\n"+log);
}
public static void main(String[] args) {
BankingTransactions a1=new BankingTransactions(101,10000);
BankingTransactions a2=new BankingTransactions(102,5000);
a1.transfer(1000,a2);
a1.transfer(500,a2,"Payment");
a1.transfer(200,a2,true);
a1.transfer(a2,300);
System.out.println("Account 1:");
a1.display();
System.out.println("Account 2:");
a2.display();
}
}

