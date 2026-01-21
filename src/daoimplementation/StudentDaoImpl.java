package daoimplementation;
import dao.StudentDao;
import db.DbConnection;
import model.Student;
import java.sql.*;
public class StudentDaoImpl implements StudentDao {
    public void addStudent(Student s) {
        try {
            Connection con = DbConnection.getConnection();
            String query = "INSERT INTO student VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getMarks());
            ps.executeUpdate();
            System.out.println("student added successfully");
        }
        catch (Exception e) {
            e.printStackTrace();
           }
    }

    public void viewStudents() {
        try {
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM student");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt(1)+ " "+rs.getString(2)+ " "+rs.getInt(3));
            }
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void updateStudentMarks(int id, int newMarks) {
        try {
            Connection con = DbConnection.getConnection();
            if (con == null) {
                System.out.println("connection failed");
                return;
            }

            String sql = "UPDATE student SET marks=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, newMarks); 
            ps.setInt(2, id);      

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("student marks updated successfully");
            } else {
                System.out.println("student id not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
 
    public void deleteStudent(int id) {
        
        	try {
                Connection con = DbConnection.getConnection();
                if (con == null) {
                    System.out.println("connection failed");
                    return;
                }
            String sql = "DELETE FROM student WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println(" student deleted successfully");
                }
            else {
                System.out.println("student id not found");
                }
        } catch (Exception e) {
            e.printStackTrace();
        }
    
    }
}
