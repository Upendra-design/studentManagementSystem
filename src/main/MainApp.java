
package main;
import java.util.Scanner;
import daoimplementation.StudentDaoImpl;
import model.Student;
public class MainApp {
    public static void main(String[] args) {

        StudentDaoImpl dao = new StudentDaoImpl();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Student Management System");
            System.out.println("1 add student");
            System.out.println("2 view students");
            System.out.println("3 update student marks");
            System.out.println("4 delete student");
            System.out.println("5 Exit");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:      
                    System.out.println("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.println("Enter Name: ");
                    String name = sc.next();
                    System.out.println("Enter Marks: ");
                    int marks = sc.nextInt();
                    Student s = new Student(id, name, marks);
                    dao.addStudent(s);
                    break;
                case 2:
                    dao.viewStudents();
                    break;
				
				 case 3:
					 System.out.print("enter id to update: ");
					 int uid = sc.nextInt();
				     System.out.print("enter new marks");
				     int newMarks = sc.nextInt();
				     dao.updateStudentMarks(uid, newMarks); 
				     break;
				
                case 4:                    
                    System.out.print("enter id to delete");
                    int did = sc.nextInt();
                    dao.deleteStudent(did);
                    break;
                case 5:               
                    System.out.println("Thank you Program exited");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println(" invalid choice try again");
            }
        }
    }
}
