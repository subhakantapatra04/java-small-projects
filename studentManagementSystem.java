import java.util.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

public class studentManagementSystem {
    static ArrayList<Student> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while(true){
            System.out.println("\n1.Add  2.View  3.Delete  4.Exit");
            int ch = sc.nextInt();

            switch(ch){
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: deleteStudent(); break;
                case 4: return;
                default: System.out.println("Invalid");
            }
        }
    }

    static void addStudent(){
        System.out.print("ID: ");
        int id = sc.nextInt();
        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Marks: ");
        int marks = sc.nextInt();

        list.add(new Student(id,name,marks));
        System.out.println("Student Added");
    }

    static void viewStudents(){
        for(Student s : list){
            System.out.println(s.id+" "+s.name+" "+s.marks);
        }
    }

    static void deleteStudent(){
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        list.removeIf(s -> s.id == id);
        System.out.println("Deleted");
    }
}