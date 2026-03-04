package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeletionClass {

    private static final String URL = "jdbc:mysql://localhost:3306/student_demo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "89103614";

    public static void main(String[] args) {

        // SQL to delete a student by email
        String sql = "DELETE FROM students WHERE email = ?";

        // Replace with the email of the student you want to delete
        String studentEmail = "gowthami1766238754261@kluniversity.in";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentEmail);

            int rows = ps.executeUpdate();
            System.out.println("Deleted Rows = " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


