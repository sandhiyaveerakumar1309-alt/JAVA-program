import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }
}

public class Capacity{
    static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {
        Event[] events = {
            new Event("Event1"),
            new Event("Event2")
        };

        Event[] result = growQueue(events, 4);

        System.out.println(result.length);
        System.out.println(result[2]);
    }
}