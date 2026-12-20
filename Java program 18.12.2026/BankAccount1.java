
class BankAccount {
    int accNo;
    String name;
    double balance;

    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accNo);
        System.out.println("Holder Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minBalance;

    // Normal constructor
    SavingsAccount(int accNo, String name, double balance,
                   double interestRate, double minBalance) {
        super(accNo, name, balance);
        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }

    // Copy constructor
    SavingsAccount(BankAccount b, double interestRate,
                   double minBalance) {
        super(b.accNo, b.name, b.balance);
        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }

    // Withdrawal method
    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    // Interest method
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest Added: " + interest);
    }
}

class BankAccount1{
    public static void main(String[] args) {

        BankAccount b = new BankAccount(101, "Arun", 10000);

        SavingsAccount s = new SavingsAccount(b, 5, 2000);

        System.out.println("Account Details:");
        s.display();

        System.out.println("\nFirst Withdrawal:");
        s.withdraw(3000);

        System.out.println("\nSecond Withdrawal:");
        s.withdraw(6000);

        System.out.println("\nCredit Interest:");
        s.creditInterest();

        System.out.println("\nFinal Balance:");
        s.display();
    }
}
