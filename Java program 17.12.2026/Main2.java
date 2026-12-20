import java.util.*;

public class Main2 {
    static void resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
    }

    public static void main(String[] args) {
        String[] roster = {"Manager", "Worker", "Staff"};

        resetShiftRoster(roster, "OPEN");

        List<String> list = Arrays.asList(roster);

        System.out.println(list);

        list.set(1, "Admin");

        System.out.println(Arrays.toString(roster));

        try {
            list.add("Worker");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements");
        }
    }
}