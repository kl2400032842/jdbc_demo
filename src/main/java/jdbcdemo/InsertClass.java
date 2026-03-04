package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertClass {

    private static final String URL = "jdbc:mysql://localhost:3306/student_demo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "89103614";

    public static void main(String[] args) {

        String sql = "INSERT INTO students(name, email) VALUES (?, ?)";
        
        // Student data
        String studentName = "Gowthami";
        String studentEmail = "gowthami" + System.currentTimeMillis() + "@kluniversity.in"; // unique email

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Set values for ?
            ps.setString(1, studentName);
            ps.setString(2, studentEmail);

            // Execute
            int rows = ps.executeUpdate();
            System.out.println("Inserted Rows = " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

