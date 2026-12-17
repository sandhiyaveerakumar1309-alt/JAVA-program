class Example {
  public static void main(String[] args) {
    int items = 20;
    float costPerItem = 12.15f;
    float totalCost = items * costPerItem;
    char currency = '$';
    System.out.println("Number of items: " + items);
    System.out.println("Cost per item: " + costPerItem + currency);
    System.out.println("Total cost = " + totalCost + currency);
  }
}
