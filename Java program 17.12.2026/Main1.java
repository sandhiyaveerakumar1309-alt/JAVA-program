import java.util.Arrays;

public class Main1 {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] a = {{"Java", 10}, {20.5, "Python"}};
        Object[][] b = {{"Java", 10}, {20.5, "Python"}};

        System.out.println(areSheetsEqual(a, b));
        System.out.println(sheetDigest(a) == sheetDigest(b));
    }
}