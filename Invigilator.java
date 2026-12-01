// We automatically assign duty limits according to the type of invigilator.

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.*;

public class Invigilator {

    private String name;
    private String type;
    private int maxDuties;
    private int dutiesSoFar;
    

    public Invigilator(String name, String type, int dutiesSoFar) {
        this.name = name;
        this.type = type;
        this.dutiesSoFar = dutiesSoFar;

        // Assign duty limits according to the invigilator type
        if (type.equalsIgnoreCase("Senior Faculty")) {
            this.maxDuties = 2;
        } else if (type.equalsIgnoreCase("Faculty")) {
            this.maxDuties = 4;
        } else if (type.equalsIgnoreCase("Lab Assistant")) {
            this.maxDuties = 6;
        } else {
            this.maxDuties = 0;
        }
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getMaxDuties() {
        return maxDuties;
    }

    public int getDutiesSoFar() {
        return dutiesSoFar;
    }

    // Display invigilator information
    public void displayInvigilator() {
        System.out.println("Name: " + name
                + " | Type: " + type
                + " | Duties: " + dutiesSoFar
                + "/" + maxDuties);
    }

    // Increase duty count when assigned to an exam
    public void incrementDuties() {
        dutiesSoFar++;
    }

    // Save invigilator to MySQL
    public static boolean saveInvigilator(Invigilator inv) {

        String sql = "INSERT INTO invigilators (name, type, duties_so_far) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, inv.getName());
            statement.setString(2, inv.getType());
            statement.setInt(3, inv.getDutiesSoFar());

            statement.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Could not save invigilator to database.");
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Load all invigilators from MySQL
    public static ArrayList<Invigilator> loadInvigilators() {

        ArrayList<Invigilator> loaded = new ArrayList<>();

        String sql = "SELECT name, type, duties_so_far FROM invigilators";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                loaded.add(new Invigilator(
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getInt("duties_so_far")));
            }

        } catch (SQLException e) {
            System.out.println("Could not load invigilators from database.");
            System.out.println(e.getMessage());
        }

        return loaded;
    }

    // Update duty count after an assignment
    public static boolean updateDuties(Invigilator inv) {

        String sql = "UPDATE invigilators SET duties_so_far = ? WHERE name = ?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, inv.getDutiesSoFar());
            statement.setString(2, inv.getName());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Could not update duties in database.");
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Delete invigilator from MySQL
    public static boolean deleteInvigilator(String name) {

        String sql = "DELETE FROM invigilators WHERE name = ?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name);
            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Could not delete invigilator from database.");
            System.out.println(e.getMessage());
            return false;
        }
    }

}

// Concepts used
// - Constructors
// - this
// - Encapsulation
// - Methods
// - Conditional statements