package dao;
import model.Student;
public interface StudentDao{
    void addStudent(Student s);
    void viewStudents();
    void deleteStudent(int id);
    void updateStudentMarks(int id,int newMarks);
}

