public class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber=accountNumber;
        this.balance=balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {}

    public double deposit(double amout)
    {
        balance=balance+amout;
        return balance;
    }
    public double withdraw(double amout)
    {
        if(amout>balance)
        {
            System.out.println("Insufficient funds");
        }
        else {
            balance=balance-amout;
        }

        return balance;
    }
    public double getBalance() {
        return balance;
    }
}
