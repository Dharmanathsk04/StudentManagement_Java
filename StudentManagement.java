
import java.util.Scanner;

class student {


    int id;
    String name;
    int marks;


    void input(Scanner sc) {

        System.out.println("Enter id :");
        id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter name :");
        name = sc.nextLine();
        System.out.println("Enter marks :");
        marks = sc.nextInt();

    }

    void display() {

        System.out.println(id+" |  "+name+" | "+marks);
    }

}


public class StudentManagement {
    
public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    student s = new student();


    while(true) {

        System.out.println("\n1.add student\n2.display student\n3.exit");
        System.out.print("choose: ");
        int choice = sc.nextInt();


        switch(choice) {

            case 1:
            s.input(sc);
            break;

            case 2:
            s.display();
            break;

            case 3:
            System.out.println("Exited");
            return;

            default:

            System.out.println("invalid choice");
        }
    }
}

}
