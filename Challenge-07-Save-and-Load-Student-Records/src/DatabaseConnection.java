import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseConnection {

      // FIELDS: Database Connection Details
      private static final String URL =
            "jdbc:mysql://localhost:3306/student_management";
      private static final String USER = "root";
      private static final String PASSWORD = "Hi_zham3124444";

      /**
       * Connects to the database.
       *
       * @return a {@link Connection} object to the database
       * @throws SQLException if the database cannot be accessed
       */
      public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
      }

      /**
       * The entry point of the application.
       * 
       * Establishes a connection to the MySQL database and displays the list of students.
       * Prints an error message and stack trace if the database connection fails.
       *
       * @param args command-line arguments passed to the application (not used)
       */
      public static void main(String[] args) {

            try (Connection connection = getConnection()) {
                  System.out.println("===== STUDENT RECORDS =====");
                  displayStudents();
            } 
            
            catch (SQLException e) {
                  System.out.println("Database connection failed!");
                  e.printStackTrace();
            }

      }

    /**
     * Retrieves and prints all student records from the database to the console.
     * 
     * Queries the {@code students} table for each student's ID, first name, and last name.
     * Prints an error message and stack trace if a database access error occurs.
     */
    public static void displayStudents() {
      String sql = "SELECT * FROM students";

      try (
            Connection connection = getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
      ) {
            while (resultSet.next()) {
                  String id = resultSet.getString("id");
                  String firstName = resultSet.getString("first_name");
                  String lastName = resultSet.getString("last_name");
                  
                  System.out.println("ID: " + id + " | Name: " + firstName + " " + lastName);
            }
      }

      catch (SQLException e) {
            System.out.println("Failed to retrieve Students!");
            e.printStackTrace();
      }
    }
}
