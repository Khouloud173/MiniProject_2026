package Classes;
import java.util.ArrayList;

public class Student extends Person {
    public String level;
    public String department;
    public ArrayList<Event> registeredEvents;

    public Student(int id, String name, String email, String level, String department) {
        super(id, name, email);
        this.level = level;
        this.department = department;
        this.registeredEvents = new ArrayList<>();
    }

    public boolean registerToEvent(Event e) {
        registeredEvents.add(e);
        return true;
    }

    public void displayMyEvents() {
        for (Event e : registeredEvents) {
            System.out.println(e);
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
