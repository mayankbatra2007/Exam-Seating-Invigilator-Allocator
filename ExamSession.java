
// This class represents an exam.
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.ArrayList;

public class ExamSession {

    private String subject;
    private String date;
    private String timeSlot;

    public ExamSession(String subject, String date, String timeSlot) {
        this.subject = subject.trim();
        this.date = date.trim();
        this.timeSlot = timeSlot.trim();
    }

    public String getSubject() {
        return subject;
    }

    public String getDate() {
        return date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    // Check whether two sessions have the same date and time
    public boolean hasSameSlot(ExamSession other) {
        return date.equalsIgnoreCase(other.date)
                && timeSlot.equalsIgnoreCase(other.timeSlot);
    }

    // Display session details
    public void displaySession() {
        System.out.printf("Subject: %-15s | Date: %-12s | Slot: %s%n",
                subject, date, timeSlot);
    }

    // Generate a formatted session report
    public String getSessionReport() {

        StringBuilder report = new StringBuilder();

        report.append("Subject: ").append(subject);
        report.append(" | Date: ").append(date);
        report.append(" | Time: ").append(timeSlot);

        return report.toString();
    }

    // Save exam session to MySQL
    public static boolean saveSession(ExamSession session) {

        String sql = "INSERT INTO exam_sessions (subject, exam_date, time_slot) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, session.getSubject());
            statement.setString(2, session.getDate());
            statement.setString(3, session.getTimeSlot());

            statement.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Could not save exam session to database.");
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Load all exam sessions from MySQL
    // loaded sessions
    public static ArrayList<ExamSession> loadSessions() {

        ArrayList<ExamSession> loaded = new ArrayList<>();

        String sql = "SELECT subject, exam_date, time_slot FROM exam_sessions";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                loaded.add(new ExamSession(
                        rs.getString("subject"),
                        rs.getString("exam_date"),
                        rs.getString("time_slot")));
            }

        } catch (SQLException e) {
            System.out.println("Could not load exam sessions from database.");
            System.out.println(e.getMessage());
        }

        return loaded;
    }
}

// Concepts used
// - Classes
// - Objects
// - Constructors
// - Encapsulation
// - Methods
