package Classes;
import Application_Gui.MainMenuFrame;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;
import java.awt.EventQueue;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

public class MainProject {

    // Single-instance lock: held for entire app lifetime
    private static FileLock instanceLock;
    private static FileChannel lockChannel;

    private static boolean acquireSingleInstanceLock() {
        try {
            File lockFile = new File(System.getProperty("java.io.tmpdir"), "EventManager.lock");
            lockChannel = new RandomAccessFile(lockFile, "rw").getChannel();
            instanceLock = lockChannel.tryLock();
            return instanceLock != null;
        } catch (Exception e) {
            return false;
        }
    }

    public static void main(String[] args) {

        // ===== SINGLE-INSTANCE LOCK =====
        if (!acquireSingleInstanceLock()) {
            javax.swing.JOptionPane.showMessageDialog(null,
                "Another instance of Event Manager is already running.\nPlease close it before starting a new one.",
                "Application Already Running",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        }

        // ===== PARTIAL TESTS =====
        System.out.println("===== PARTIAL TESTS =====");

        Student student1 = new Student(1, "Ali", "ali@univ.dz", "L2", "Computer Science");
        System.out.println("ID: " + student1.id + ", Name: " + student1.name + ", Email: " + student1.email);
        System.out.println("Level: " + student1.level + ", Department: " + student1.department);

        Organizer org1 = new Organizer(10, "Sara", "sara@univ.dz", "Tech Club");
        System.out.println("ID: " + org1.id + ", Name: " + org1.name + ", Email: " + org1.email);
        System.out.println("Club: " + org1.clubName);

        System.out.println();

        // ===== GLOBAL TEST =====
        System.out.println("===== GLOBAL TEST =====");

        Student amine = new Student(2, "Amine", "amine@univ.dz", "L3", "Computer Science");
        Student lina  = new Student(3, "Lina",  "lina@univ.dz",  "L2", "Mathematics");

        Event javaWorkshop    = new Event("E01", "Java Workshop",     "2026-04-10", 9,  11, 2);
        Event aiSeminar       = new Event("E02", "AI Seminar",        "2026-04-10", 9,  11, 30);
        Event roboticsSession = new Event("E03", "Robotics Session",  "2026-04-11", 14, 16, 20);

        System.out.println("--- Register students in Java Workshop ---");

        if (!javaWorkshop.isFull()) {
            if (javaWorkshop.addStudent(amine)) {
                amine.registerToEvent(javaWorkshop);
                System.out.println("Amine registered successfully in Java Workshop");
            }
        }

        if (!javaWorkshop.isFull()) {
            if (javaWorkshop.addStudent(lina)) {
                lina.registerToEvent(javaWorkshop);
                System.out.println("Lina registered successfully in Java Workshop");
            }
        }

        javaWorkshop.addStudent(new Student(4, "Omar", "omar@univ.dz", "L1", "Physics"));

        System.out.println();
        System.out.println("--- Try conflicting registration for Amine ---");

        for (Event registered : amine.registeredEvents) {
            if (registered.hasConflict(aiSeminar)) {
                System.out.println("Schedule conflict for " + amine.name +
                        " between " + registered.title + " and " + aiSeminar.title);
                break;
            }
        }

        System.out.println();
        System.out.println("--- Register Amine in non-conflicting event ---");

        boolean conflict2 = false;
        for (Event registered : amine.registeredEvents) {
            if (registered.hasConflict(roboticsSession)) {
                conflict2 = true;
                break;
            }
        }
        if (!conflict2 && !roboticsSession.isFull()) {
            roboticsSession.addStudent(amine);
            amine.registerToEvent(roboticsSession);
            System.out.println("Amine registered successfully in Robotics Session");
        }

        System.out.println();
        System.out.println("===== EVENT DETAILS =====");
        System.out.println("Event Code: " + javaWorkshop.code);
        System.out.println("Title: " + javaWorkshop.title);
        System.out.println("Date: " + javaWorkshop.date);
        System.out.println("Time: " + javaWorkshop.startHour + " - " + javaWorkshop.endHour);
        System.out.println("Max Participants: " + javaWorkshop.maxParticipants);
        System.out.println("Current Participants: " + javaWorkshop.students.size());
        System.out.println("Remaining Places: " + (javaWorkshop.maxParticipants - javaWorkshop.students.size()));
        System.out.println("...............");

        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize FlatLaf");
        }

        EventQueue.invokeLater(() -> {
            new MainMenuFrame().setVisible(true);
        });
    }
}
