import java.sql.*;
import java.util.Scanner;

public class Employee_Database_App {
    private static final String URL = "jdbc:mysql://localhost:3306/Employee_DB";
    private static final String USER = "root";     // change to your DB username
    private static final String PASSWORD = "root"; // change to your DB password

    private Connection conn;
    private Scanner scanner;

    public Employee_Database_App() {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Database connected successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        scanner = new Scanner(System.in);
    }

    // Add Employee
    public void addEmployee() {
        try {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Job Title: ");
            String jobTitle = scanner.nextLine();
            System.out.print("Enter Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();

            String sql = "INSERT INTO employee(name, job_title, salary) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, jobTitle);
            pstmt.setDouble(3, salary);
            pstmt.executeUpdate();

            System.out.println("✅ Employee added!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Employees
    public void viewEmployees() {
        try {
            String sql = "SELECT * FROM employee";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\nID | Name | Job Title | Salary");
            System.out.println("--------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("job_title") + " | " +
                        rs.getDouble("salary"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Employee
    public void updateEmployee() {
        try {
            System.out.print("Enter Employee ID to Update: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter New Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();

            String sql = "UPDATE employee SET salary=? WHERE id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setDouble(1, salary);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();

            System.out.println("✅ Employee updated!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Employee
    public void deleteEmployee() {
        try {
            System.out.print("Enter Employee ID to Delete: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            String sql = "DELETE FROM employee WHERE id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();

            System.out.println("✅ Employee deleted!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Menu
    public void startApp() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Employee DB Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> exit = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) {
        Employee_Database_App app = new Employee_Database_App();
        app.startApp();
    }
}
