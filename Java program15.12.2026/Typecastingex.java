public class Typecastingex{
    public static void main(String args[]){

        //int to double typecasting
        int maxScore = 250;

        int userScore = 80;

        double persentage = (double)userScore / maxScore * 100.0d;

        System.out.println("Percentage is : " + persentage);


        //double to int typecasting
        double maxValue = 500.23;

        double uservalue = 482.84;

        int percentage = (int) (uservalue / maxValue * 100);

        System.out.println("Percentage is : " + percentage);
    }
}