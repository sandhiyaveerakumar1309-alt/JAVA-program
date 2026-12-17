public class StringsBuilder{
    public static void main(String args[]){
        StringBuilder s = new StringBuilder("Hello");
        s.append(" World");
        System.out.println(s);

        StringBuilder sb = new StringBuilder();
        sb.append("I am ");
        sb.append("Sandhiya ");
        sb.append("form ");
        sb.append("Palladam");

        System.out.println(sb);

        StringBuilder ss = new StringBuilder("I like cats");
        System.out.println(ss);
        ss.insert(2,"not ");
        System.out.println(ss);
        ss.replace(10,14," Dog");
        System.out.println(ss);
        ss.delete(2,5);
        System.out.println(ss);
    }
}