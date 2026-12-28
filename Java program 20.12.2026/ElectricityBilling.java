class Consumer {
    int consumerNo;
    double units;
    static double rate = 5.50;

    Consumer(int consumerNo, double units) {
        this.consumerNo = consumerNo;
        this.units = units;
    }

    static void changeRate(double r) {
        rate = r;
    }

    static double calculateBill(double units) {
        return units * rate;
    }

    void display() {
        System.out.println("Consumer No: " + consumerNo);
        System.out.println("Units: " + units);
        System.out.println("Bill: Rs." + calculateBill(units));
    }

    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        System.out.println("Old Rate:");
        c1.display();
        c2.display();

        Consumer.changeRate(6.50);

        System.out.println("\nNew Rate:");
        c1.display();
        c2.display();
    }
}