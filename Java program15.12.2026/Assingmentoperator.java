public class Assingmentoperator{
    public static void main(String args[]){
        int a = 20;
        int b = 40;

        System.out.println(a+=b);//a=a+b  20+40=60
        System.out.println(a-=b);//a=a-b  60-40=20
        System.out.println(a*=b);//a=a*b  20*40=800
        System.out.println(a/=b);//a=a/b  800/40=20
        System.out.println(a%=b);//a=a%b  20%40=20

        int c = 4;
        int d = 5;

        System.out.println(c&=d);//c=c&d 4&5=4
        System.out.println(c|=d);//c=c|d 4|5=5
        System.out.println(c^=d);//c=c^d 5^5=0
        System.out.println(c>>=d);//c=c>>d 0>>5=0
        System.out.println(c<<=d);//c=c<<d 0<<5=0
    }
}