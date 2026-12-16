package Classes;

public class Registration {
    public String registrationId;
    public String registrationDate;
    public String status;
    public Student student;
    public Event event;

    // Aliases for easier access
    public String id;
    public String date;

    public Registration(String registrationId, Student student, Event event, String registrationDate, String status) {
        this.registrationId = registrationId;
        this.student = student;
        this.event = event;
        this.registrationDate = registrationDate;
        this.status = status;
        this.id = registrationId;
        this.date = registrationDate;
    }

    @Override
    public String toString() {
        return registrationId + " - " + student.name + " - " + event.title;
    }
}
