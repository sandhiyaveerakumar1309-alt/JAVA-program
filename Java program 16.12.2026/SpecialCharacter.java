public class SpecialCharacter{
    public static void main(String args[]){

        String text = "We are the so-called \"Vikings\" from the north.";//The sequence \"  inserts a double quote in a string
        System.out.println("Text :" +text);

        String text1 = "It\'s my phone";//The sequence \'  inserts a single quote in a string
        System.out.println("Text : " + text1);

        String text2 = "The charater \\ is called backslash.";//The sequence \\  inserts a single backslash in a string
        System.out.println(text2);

        String name = "Sathya\nShree";//next line
        System.out.println(name);

        String name1 = "Hello\bWorld";//Backspace
        System.out.println(name1);

        String name2 = "Hello\tWorld";//Tab	
        System.out.println(name2);

        String name3 = "Hello\rWorld";//Carriage Return	
        System.out.println(name3);

        String name4 = "Hello\fWorld";//Form Feed
        System.out.println(name4);

    }

}