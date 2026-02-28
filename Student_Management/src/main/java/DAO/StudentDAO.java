package DAO;

import java.util.List;
import model.Student;

public interface StudentDAO {

    void addStudent(Student student) throws Exception;
    List<Student> viewAllStudents() throws Exception;
    void updateEmailByMobile(long mobile, String newEmail) throws Exception;
    void deleteStudentById(int id) throws Exception;
}