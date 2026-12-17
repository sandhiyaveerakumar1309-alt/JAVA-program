public class Typecasting{
    public static void main(String args[]){
        //Widening casting
        int myNum = 10;
        double myDouble = myNum;


        System.out.println(myNum);
        System.out.println(myDouble);


        //Narrowing casting
        double myDouble1 = 10.24d;
        float myFloat = (float) myDouble1;
        int myInt = (int) myFloat;
        byte myByte = (byte) myFloat;


        System.out.println(myDouble1);
        System.out.println(myFloat);
        System.out.println(myInt);
        System.out.println(myByte);
    }
}