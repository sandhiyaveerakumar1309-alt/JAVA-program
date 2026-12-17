public class concatenation{
    public static void main(String args[]){
        String firstname = "Sathya ";
        String lastname = "Shree";
        int age = 17;
        System.out.println("Name :" + firstname + "  " + lastname);

        String fullname = firstname+lastname;
        System.out.println("My name is " + fullname + ". Iam " +age + " years old.");


        //concat() method
        String a = "Hii ";
        String b = "Sathya Shree.";
        String c = "How are you.";
        System.out.println(a.concat(b));
 
        String text = a.concat(b).concat(c);
        System.out.println("Text :" +text);
    }
}