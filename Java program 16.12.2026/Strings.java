public class Strings{
    public static void main(String args[]){
        String text = "Welcome to JAVA Programming";
        
        System.out.println(text);//print text
        System.out.println("Length is " + text.length());//print text length form 1

        String text1 = "This is Java Program";

        System.out.println("Upper Case : " +text1.toUpperCase());//change all into upper case letter
        System.out.println("Lower Case : " +text1.toLowerCase());//change all into lower case letter

        System.out.println(text1.indexOf("Java"));//print index of given text and the index will start from 0
        System.out.println(text.charAt(6));//print the charater of given text and the index w
        
        String text2 = "  Hello World  ";
        System.out.println("Before : [" + text2 + "]");
        System.out.println("After : [" + text2.trim() + "]");//Removing Whitespace

    }
}