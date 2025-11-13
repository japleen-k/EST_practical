import java.sql.*;

public class JapleenFixed {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/BB_COMPANY?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "Kaur@0987"; 

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.err.println("Driver not found");
            return;
        }
        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement()) {

            stmt.executeUpdate("TRUNCATE TABLE emp");
            System.out.println("Table truncated.");

            String insertSql = "INSERT INTO emp (emp_id, name, salary) VALUES (?, ?, ?)";
            try (PreparedStatement insertPs = con.prepareStatement(insertSql)) {
                insertPs.setInt(1, 101);
                insertPs.setString(2, "Aman");
                insertPs.setDouble(3, 45000);
                insertPs.executeUpdate();

                insertPs.setInt(1, 102);
                insertPs.setString(2, "Krish");
                insertPs.setDouble(3, 60000);
                insertPs.executeUpdate();

                insertPs.setInt(1, 103);
                insertPs.setString(2, "Rohit");
                insertPs.setDouble(3, 52000);
                insertPs.executeUpdate();
            }
            System.out.println("Employee records inserted successfully!\n");

            String selectQuery = "SELECT emp_id, name, salary FROM emp";
            try (ResultSet rs = stmt.executeQuery(selectQuery)) {
                System.out.println("Employee Details:");
                System.out.println("-----------------");
                while (rs.next()) {
                    int id = rs.getInt("emp_id");
                    String name = rs.getString("name");
                    double salary = rs.getDouble("salary");
                    System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
                }
            }

            String updateQuery = "UPDATE emp SET salary = ? WHERE emp_id = ?";
            try (PreparedStatement updatePs = con.prepareStatement(updateQuery)) {
                updatePs.setDouble(1, 65000);
                updatePs.setInt(2, 102);
                int u = updatePs.executeUpdate();
                System.out.println("\nSalary updated for emp_id 102. Rows affected: " + u);
            }

            String deleteQuery = "DELETE FROM emp WHERE emp_id = ?";
            try (PreparedStatement deletePs = con.prepareStatement(deleteQuery)) {
                deletePs.setInt(1, 103);
                int d = deletePs.executeUpdate();
                System.out.println("Employee with emp_id 103 deleted. Rows affected: " + d);
            }

            try (ResultSet rs = stmt.executeQuery(selectQuery)) {
                System.out.println("\nFinal Employee Details:");
                System.out.println("----------------------");
                while (rs.next()) {
                    int id = rs.getInt("emp_id");
                    String name = rs.getString("name");
                    double salary = rs.getDouble("salary");
                    System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
                }
            }

        } catch (SQLException e) {
            System.err.println("SQL error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
