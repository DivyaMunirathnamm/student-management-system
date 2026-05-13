import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_management";
        String user = "root";
        String password = "your_password";

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully");

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Roll Number: ");
            String roll = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            System.out.print("Enter Attendance: ");
            int attendance = sc.nextInt();

            String query = "INSERT INTO students(name, roll_number, department, marks, attendance) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, roll);
            pst.setString(3, dept);
            pst.setInt(4, marks);
            pst.setInt(5, attendance);

            int rows = pst.executeUpdate();

            if(rows > 0) {
                System.out.println("Student Added Successfully");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}