import java.util.Scanner;
public class Student {
    String usn;
    String name;
    String branch;
    String phone;

    void read(){
        Scanner sc =new Scanner(System.in);
        System.out.print("enter the usn:");
        usn=sc.next();
        System.out.print("enter the name:");
        name=sc.next();
        System.out.print("enter the branch:");
        branch=sc.next();
        System.out.print("enter the phone number:");
        phone=sc.next();

        sc.close();
    }

    void display(){
        System.out.print(usn);
        System.out.print("\t\t" + name);
        System.out.print("\t\t" + branch);
        System.out.print("\t\t" + phone);
        System.out.println();
    }

    public static void main(String[] args){
        int i, n;
        Scanner sc =new Scanner(System.in);
        System.out.print("enter the number of students:");
        n=sc.nextInt();
        Student s[] = new Student[n];
        for(i=0; i<n; i++){
            System.out.println("\nEnter the details of student: " + ( i + 1));
            s[i] = new Student();
            s[i].read();

        }
        System.out.println("\n-------Student Details-------");
        System.out.println("USN\t\tname\t\tbranch\t\tphone");
        for(i=0; i<n; i++){
            s[i].display();
        }
        sc.close();
    }   
}
