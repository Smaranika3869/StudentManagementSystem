package week4Project;



import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n========== Student Management System ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();


                    Student student = new Student(name, age, course);

                    dao.addStudent(student);

                    break;

                case 2:

                    dao.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Course: ");
                    course = sc.nextLine();

                    

                    Student updatedStudent = new Student(id, name, age, course);

                    dao.updateStudent(updatedStudent);

                    break;

                case 4:

                    System.out.print("Enter Student ID to Delete: ");
                    id = sc.nextInt();

                    dao.deleteStudent(id);

                    break;

                case 5:

                    System.out.println("Thank You!");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }

}