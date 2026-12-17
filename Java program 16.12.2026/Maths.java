public class Maths{
    public static void main(String args[]){
        int x = 10;
        int y = 20;
        System.out.println(Math.max(x,y));//Maximun

        System.out.println(Math.min(x,y));//Minimum

        float a = -5.12f;
        System.out.println(Math.abs(a));//Absolute

        int p = 81;
        System.out.println(Math.sqrt(p));//square root

        int r = 3;
        int s = 5;
        System.out.println(Math.pow(r,s));//power
        
        //randoms numbers
        System.out.println(Math.random());

        int randomnum = (int)(Math.random() * 10);
        System.out.println(randomnum);

        int randomnum1 = (int)(Math.random()*100) + 1 ;
        System.out.println(randomnum1);
        
        //rounding methods
        float q = 5.4f;
        System.out.println(Math.round(q));
        System.out.println(Math.ceil(q));
        System.out.println(Math.floor(q));

    }
}