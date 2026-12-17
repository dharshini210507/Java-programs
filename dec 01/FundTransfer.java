public class FundTransfer {
    double balance = 50000.0;
    void transfer(long accountNumber, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        }
        else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("NEFT Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transaction Fee: Rs. 0");
            System.out.println("Remaining Balance: Rs. " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }
    void transfer(String upiId, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        }
        else if (amount > 100000) {
            System.out.println("UPI Transfer Rejected: Limit Exceeded");
        }
        else if (amount <= balance) {
            balance = balance - amount;

            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Remaining Balance: Rs. " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }
    void transfer(long accountNumber, double amount, boolean isImmediate) {
        if (isImmediate) {
            double fee = 5 + (5 * 18 / 100.0);
            double totalAmount = amount + fee;
            if (amount <= 0) {
                System.out.println("Invalid amount");
            }
            else if (totalAmount <= balance) {
                balance = balance - totalAmount;
                System.out.println("IMPS Transfer Successful");
                System.out.println("Account Number: " + accountNumber);
                System.out.println("Transaction Fee: Rs. " + fee);
                System.out.println("Remaining Balance: Rs. " + balance);
            }
            else {
                System.out.println("Insufficient Balance");
            }
        }
        else {
            transfer(accountNumber, amount);
        }
    }    
    void transfer(String mobileNumber, int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        }
        else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Remaining Balance: Rs. " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }
    public static void main(String[] args) {
        FundTransfer obj = new FundTransfer();
        obj.transfer(1234567890L, 5000.0);
        obj.transfer("keerthi@upi", 2000.0);
        obj.transfer(9876543210L, 3000.0, true);
        obj.transfer("9876543210", 1000);
    }
}