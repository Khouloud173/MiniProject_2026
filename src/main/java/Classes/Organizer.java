package Classes;

import java.util.ArrayList;

public class Organizer extends Person {
    public String clubName;
    public ArrayList<Event> managedEvents;

    public Organizer(int id, String name, String email, String clubName) {
        super(id, name, email);
        this.clubName = clubName;
        this.managedEvents = new ArrayList<>();
    }

    public void createEvent(Event e) {
        managedEvents.add(e);
    }

    public void displayManagedEvents() {
        for (Event e : managedEvents) {
            System.out.println(e);
        }
    }

    @Override
    public void mainTest() {
        System.out.println("ID: " + this.id + ", Name: " + this.name + ", Email: " + this.email);
        System.out.println("Club: " + this.clubName);
    }
}