import java.util.Arrays;

public class ParallelPrefix {
    static double[] computeDailyBalances(double initialCapital, double[] factors) {
        double[] balance = Arrays.copyOf(factors, factors.length);

        Arrays.parallelPrefix(balance, (a, b) -> a * b);

        Arrays.setAll(balance, i -> initialCapital * balance[i]);

        return balance;
    }

    public static void main(String[] args) {
        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(1000, factors);

        System.out.println(Arrays.toString(result));
    }
}