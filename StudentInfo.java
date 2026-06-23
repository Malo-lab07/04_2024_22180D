import java.util.Scanner;

public class StudentInfo{
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String f_name,depmt,  sid;
        String gender;
        short level;
        int age;
        double gpa;



        System.out.println("Enter your FullName");
        f_name = input.nextLine();

        System.out.println("Enter your Index number");
        sid = input.next();

        System.out.println("Enter your Age");
        age = input.nextInt();
        input.nextLine();

        System.out.println("Enter your Gender");
        gender = input.nextLine();

        System.out.println("Enter your Department");
        depmt = input.next();

        System.out.println("Enter your Level");
        level = input.nextShort();

        System.out.println("Enter your GPA");
        gpa = input.nextFloat();

        System.out.println("=====STUDENT PROFILE=====\n");
        System.out.printf("Name: %S\n", f_name);

        System.out.printf("Index: %S\n",sid);

        System.out.printf("Age: %d\n", age);

        System.out.printf("Gender: %s\n", gender);

        System.out.printf("Department %s\n", depmt);

        System.out.printf("Level: %d\n", level);

        System.out.printf("GPA: %f\n", gpa);

        if(age>=18){
            System.out.println("\nAdult Status: YES");
        }else {
            System.out.println("\nAdult Status: NO");
        }

       if (gpa<=4.0){
           System.out.println("Academic Class: First Class\n");
       } else if (gpa<=3.49) {
           System.out.println("Academic Class: Second Class\n");

       } else if (gpa<=2.99) {
           System.out.println("Academic Class: Second Class lower\n");
       }else if (gpa<=2.4){
           System.out.println("Academic Class: Pass");
       }
        System.out.println("========================================");


    }
}
