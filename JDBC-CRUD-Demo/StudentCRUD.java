import java.sql.*;

public class StudentCRUD {

    static String url = "jdbc:sqlite:database/demo.db";

    public static void main(String[] args) {

        Connection conn = null;
        PreparedStatement insertStmt = null;
        PreparedStatement updateStmt = null;
        PreparedStatement deleteStmt = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // Load JDBC Driver
            Class.forName("org.sqlite.JDBC");

            // Establish Connection
            conn = DriverManager.getConnection(url);
            System.out.println("Database Connected Successfully!");

            //  INSERT
            String insertSQL = "INSERT INTO students(name,email,course) VALUES(?,?,?)";
            insertStmt = conn.prepareStatement(insertSQL);
            insertStmt.setString(1, "Pooja");
            insertStmt.setString(2, "pooja@gmail.com");
            insertStmt.setString(3, "Java");
            insertStmt.executeUpdate();
            System.out.println("Student Inserted Successfully!");

            //  SELECT
            String selectSQL = "SELECT * FROM students";
            stmt = conn.createStatement();
            rs = stmt.executeQuery(selectSQL);

            System.out.println("\nStudent Records:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("course"));
            }

            //  UPDATE
            String updateSQL = "UPDATE students SET course=? WHERE name=?";
            updateStmt = conn.prepareStatement(updateSQL);
            updateStmt.setString(1, "Advanced Java");
            updateStmt.setString(2, "Pooja");
            updateStmt.executeUpdate();
            System.out.println("\nStudent Updated Successfully!");

            // DELETE
            String deleteSQL = "DELETE FROM students WHERE name=?";
            deleteStmt = conn.prepareStatement(deleteSQL);
            deleteStmt.setString(1, "Pooja");
            deleteStmt.executeUpdate();
            System.out.println("Student Deleted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                //  Close All Resources
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (insertStmt != null) insertStmt.close();
                if (updateStmt != null) updateStmt.close();
                if (deleteStmt != null) deleteStmt.close();
                if (conn != null) conn.close();

                System.out.println("\nAll Resources Closed Successfully!");

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}