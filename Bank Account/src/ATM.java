public class ATM {
    double balance;

    public ATM(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void checksole() {
        System.out.println("Your current balance :"+balance);
    }

    public void deposit(double amount) {
        if(amount>0)
        {
            balance+=amount;
            System.out.println("Deposit successful! New balance: " + balance + " DH");
        }
        else {
            System.out.println("error :The deposit amount must be positive.");
        }
    }
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Error: Insufficient balance!");
        } else if (amount <= 0) {
            System.out.println("Error: The amount must be positive!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful! New balance: " + balance + " DH");
        }
    }

}
