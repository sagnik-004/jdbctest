package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class MySQLStudentDAO implements StudentDAO {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/student_management?user=root&password=root");
    }

    @Override
    public void addStudent(Student student) throws Exception {
        String query = "INSERT INTO student_details (Student_Name,Student_Email,Student_Age,Student_Mobile) VALUES (?,?,?,?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setLong(4, student.getMobile());

            ps.executeUpdate();
            System.out.println("Student added successfully.");
        }
    }

    @Override
    public List<Student> viewAllStudents() throws Exception {
        String query = "SELECT * FROM student_details";
        List<Student> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("Student_ID"),
                    rs.getString("Student_Name"),
                    rs.getString("Student_Email"),
                    rs.getInt("Student_Age"),
                    rs.getLong("Student_Mobile")
                );
                list.add(s);
            }
        }
        return list;
    }

    @Override
    public void updateEmailByMobile(long mobile, String newEmail) throws Exception {
        String query = "UPDATE student_details SET Student_Email=? WHERE Student_Mobile=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, newEmail);
            ps.setLong(2, mobile);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Email updated." : "Student not found.");
        }
    }

    @Override
    public void deleteStudentById(int id) throws Exception {
        String query = "DELETE FROM student_details WHERE Student_ID=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student deleted." : "Student not found.");
        }
    }
}
