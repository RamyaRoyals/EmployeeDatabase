import java.sql.*;
import java.util.Scanner;

public class EmployeeDatabaseApp {

    static final String URL = "jdbc:mysql://localhost:3306/task7"; 
    static final String USER = "root";
    static final String PASSWORD = "ramya123";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("✅ Database connected successfully!");

            // Create table if not exists
            String createTable = """
                CREATE TABLE IF NOT EXISTS employees (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(50),
                    role VARCHAR(50),
                    salary DOUBLE
                )
                """;
            con.createStatement().execute(createTable);

            while (true) {
                System.out.println("\n===== Employee Database Menu =====");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> addEmployee(con, sc);
                    case 2 -> viewEmployees(con);
                    case 3 -> updateEmployee(con, sc);
                    case 4 -> deleteEmployee(con, sc);
                    case 5 -> {
                        System.out.println("👋 Exiting... Goodbye Ramya!");
                        return;
                    }
                    default -> System.out.println("❌ Invalid choice! Try again.");
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Database Error: " + e.getMessage());
        }
    }

    private static void addEmployee(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Role: ");
        String role = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        String insert = "INSERT INTO employees (name, role, salary) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(insert)) {
            ps.setString(1, name);
            ps.setString(2, role);
            ps.setDouble(3, salary);
            ps.executeUpdate();
            System.out.println("✅ Employee added successfully!");
        }
    }

    private static void viewEmployees(Connection con) throws SQLException {
        String query = "SELECT * FROM employees";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(query)) {
            System.out.println("\n--- Employee List ---");
            System.out.printf("%-5s %-15s %-15s %-10s%n", "ID", "Name", "Role", "Salary");
            System.out.println("--------------------------------------------");
            while (rs.next()) {
                System.out.printf("%-5d %-15s %-15s %-10.2f%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("role"),
                        rs.getDouble("salary"));
            }
        }
    }

    private static void updateEmployee(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new Role: ");
        String role = sc.nextLine();
        System.out.print("Enter new Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        String update = "UPDATE employees SET role = ?, salary = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(update)) {
            ps.setString(1, role);
            ps.setDouble(2, salary);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Employee updated successfully!");
            else
                System.out.println("⚠️ Employee not found.");
        }
    }

    private static void deleteEmployee(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        String delete = "DELETE FROM employees WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(delete)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("🗑️ Employee deleted successfully!");
            else
                System.out.println("⚠️ Employee not found.");
        }
    }
}
