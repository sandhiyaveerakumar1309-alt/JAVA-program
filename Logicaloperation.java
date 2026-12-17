public class Logicaloperation{
    public static void main(String[] args) {
        int age = 20;
        boolean haveID = true;

        System.out.println("Can vote: " + (age >= 18 && haveID));
        System.out.println("Eligible: " + (age >= 18 || haveID));
        System.out.println("No ID: " + (!haveID));
    }
}