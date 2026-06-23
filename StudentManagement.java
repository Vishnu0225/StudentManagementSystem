
import java.util.*;

public class StudentManagement {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> student = new ArrayList<>();
        int choice = 0;
        while(choice != 6){
            System.out.println("1.Add the student");
            System.out.println("2.View the all students");
            System.out.println("3.Search the student by ID");
            System.out.println("4.Update the student");
            System.out.println("5.Delete the student");
            System.out.println("Exit");

            System.out.println("Enter the choice:");
            choice = sc.nextInt();

            switch (choice) {
            case 1:
                addStudent(student, sc);
                break;
            case 2:
                viewStudent(student);
                break;
            case 3:
                searchStudent(student, sc);
                break;
            case 4:
                updateStudent(student, sc);
                break;
            case 5:
                deleteStudent(student, sc);
                break;
            case 6:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("You enter wrong choice");
                break;
            }
        }
    }
    public static void addStudent(ArrayList<Student> student, Scanner sc){
        System.out.println("Enter the Id");
        int id = sc.nextInt();

        System.out.println("ENter the name:");
        String name = sc.next();

        System.out.println("Enter the age:");
        int age = sc.nextInt();

        System.out.println("Enter the branch:");
        String branch = sc.next();

        boolean duplicate = false;

        for(int i = 0;i < student.size();i++){
            if(id == student.get(i).getId()){
                duplicate = true;
                System.out.println("Already student is here.");
                break;
            }
        }
        if(!duplicate){
            Student st = new Student(id, name, age, branch);
            student.add(st);
            System.out.println("Student added successfully");
        }
        System.out.println();
    }
    public static void viewStudent(ArrayList<Student> student){
        if(student.isEmpty()){
            System.out.println("No student available");
        }
        for(int i = 0;i < student.size();i++){
            System.out.println(student.get(i));
        }
        System.out.println();
    }
    public static void searchStudent(ArrayList<Student> student,Scanner sc){
        System.out.println("Enter the student Id:");
        int searchid = sc.nextInt();

        boolean found = false;

        for(int i = 0;i < student.size();i++){
            if(searchid == student.get(i).getId()){
                found = true;
                System.out.println("The student is:");
                System.out.println(student.get(i));
                break;
            }
        }
        if(!found){
            System.out.println("you entered wrong student details");
        }
        System.out.println();
    }
    public static void updateStudent(ArrayList<Student> student,Scanner sc){
        System.out.println("Enter the ID to update:");
        int updid = sc.nextInt();
        boolean updatedfound = false;
        for(int i = 0;i < student.size();i++){
            if(updid == student.get(i).getId()){
                updatedfound = true;
                System.out.println(student.get(i));
                System.out.println();
                System.out.println("Enter the new name:");
                String newname = sc.next();
                student.get(i).setName(newname);
                System.out.println("Enter the age:");
                int newage = sc.nextInt();
                student.get(i).setAge(newage);
                System.out.println("Enter the new branch:");
                String newbranch = sc.next();
                student.get(i).setBranch(newbranch);

                System.out.println(student.get(i));
                break;
            }
        }
        if(!updatedfound){
            System.out.println("You entered wrong student details");
        }
        System.out.println();
    }
    public static void deleteStudent(ArrayList<Student> student,Scanner sc){
        System.out.println("Enter the ID:");
        int deleteid = sc.nextInt();
        boolean deletefound = false;
        for(int i = 0;i < student.size();i++){
            if(deleteid == student.get(i).getId()){
                deletefound = true;
                student.remove(i);
                System.out.println("Successfully deleted the student");
                break;
            }
        }
        if(!deletefound){
            System.out.println("You enter wrong student details");
        }
        System.out.println();
    }
}