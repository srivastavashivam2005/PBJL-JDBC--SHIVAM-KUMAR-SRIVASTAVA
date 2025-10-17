import java.sql.*;
import java.util.*;

public class StudentManagementApp {

    // ===== MODEL =====
    static class Student {
        private int studentID;
        private String name;
        private String department;
        private double marks;

        public Student(int studentID, String name, String department, double marks) {
            this.studentID = studentID;
            this.name = name;
            this.department = department;
            this.marks = marks;
        }

        public int getStudentID() { return studentID; }
        public String getName() { return name; }
        public String getDepartment() { return department; }
        public double getMarks() { return marks; }
    }

    // ===== CONTROLLER =====
    static class StudentDAO {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "yourpassword";

        public void addStudent(Student s) {
            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = con.prepareStatement("INSERT INTO Student VALUES(?,?,?,?)")) {
                ps.setInt(1, s.getStudentID());
                ps.setString(2, s.getName());
                ps.setString(3, s.getDepartment());
                ps.setDouble(4, s.getMarks());
                ps.executeUpdate();
                System.out.println("Student added successfully.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void viewStudents() {
            try (Connection con = DriverManager.getConnection(url, user, password);
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                System.out.println("StudentID | Name | Department | Marks");
                while (rs.next())
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | " + rs.getDouble(4));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void updateStudent(int id, double marks) {
            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = con.prepareStatement("UPDATE Student SET Marks=? WHERE StudentID=?")) {
                ps.setDouble(1, marks);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();
                if (rows > 0) System.out.println("Student updated successfully.");
                else System.out.println("Student not found.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void deleteStudent(int id) {
            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = con.prepareStatement("DELETE FROM Student WHERE StudentID=?")) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                if (rows > 0) System.out.println("Student deleted successfully.");
                else System.out.println("Student not found.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // ===== VIEW (Main Menu) =====
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Update Student");
            System.out.println("4.Delete Student");
            System.out.println("5.Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 5) {
                System.out.println("Exiting...");
                break;
            }

            switch (ch) {
                case 1:
                    System.out.print("Enter ID, Name, Department, Marks: ");
                    int id = sc.nextInt();
                    String name = sc.next();
                    String dept = sc.next();
                    double marks = sc.nextDouble();
                    dao.addStudent(new Student(id, name, dept, marks));
                    break;

                case 2:
                    dao.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter StudentID and new marks: ");
                    id = sc.nextInt();
                    marks = sc.nextDouble();
                    dao.updateStudent(id, marks);
                    break;

                case 4:
                    System.out.print("Enter StudentID to delete: ");
                    id = sc.nextInt();
                    dao.deleteStudent(id);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}
