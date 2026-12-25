import java.util.*;
import model.Student;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        String rollNo = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        Student s = new Student(
                rollNo, name, email, phone, dept, year
        );
  
        /*testing purpose
        Student s = new Student(
                "25N81A6631", "Arjun", "arjun@gmail.com","8247706241", "AIML", 2
        );
        //checking whether the data inserts into DB or not
        StudentController.addStudent(s);

        */
    }
}
