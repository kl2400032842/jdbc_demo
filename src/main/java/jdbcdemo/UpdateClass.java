package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateClass {

    private static final String URL =
            "jdbc:mysql://localhost:3306/student_demo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "89103614";

    public static void main(String[] args) {

        // Update the name of a student by email
        String sql = "UPDATE students SET name = ? WHERE email = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Gowthami");  // new name
            ps.setString(2, "new2400032842@kluniversity.in");  // email of student to update

            int rows = ps.executeUpdate();
            System.out.println("Updated Rows = " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
