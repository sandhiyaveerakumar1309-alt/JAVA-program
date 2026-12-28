class Banks {
    int accNo;
    double balance;
    static double rate = 6.0;

    Banks(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    static void changeRate(double r) {
        rate = r;
    }

    static double calculateInterest(double balance) {
        return balance * rate / 100;
    }

    void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(balance));
    }

    public static void main(String[] args) {
        Bank b1 = new Bank(101, 10000);
        Bank b2 = new Bank(102, 20000);

        System.out.println("Before Rate Change:");
        b1.display();
        b2.display();

        Bank.changeRate(8.0);

        System.out.println("\nAfter Rate Change:");
        b1.display();
        b2.display();
    }
}