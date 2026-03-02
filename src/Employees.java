//import javax.swing.text.Utilities;
import java.util.Scanner;
import java.util.UUID;

public class Employees extends Showroom implements Utilities{
    String Showroom_name;
    String emp_id;
    String emp_name;
    String emp_department;
    String emp_type;
    int emp_salary;
    String emp_address;
    int emp_age;
    long emp_phone_no;
    String emp_email;




    @Override
    public void get_details(){
        System.out.println("Showroom Name: " +Showroom_name);
        System.out.println("ID: " +emp_id);
        System.out.println("Name: " +emp_name);
        System.out.println("Department: " +emp_department);
        System.out.println("type: " +emp_type);
        System.out.println("Salary: " +emp_salary);
        System.out.println("Address: " +emp_address);
        System.out.println("Age: " +emp_age);
        System.out.println("Phone Number: " +emp_phone_no);
        System.out.println("Email ID: " +emp_email);


    }

    @Override
    public void set_details(){
        Scanner in = new Scanner(System.in);
        UUID uuid = UUID.randomUUID();
        emp_id = String.valueOf(uuid);

        System.out.println("<========== *** ENTER EMPLOYEE DETAILS *** ==========>");
        System.out.println();

        System.out.print("SHOWROOM NAME: ");
        Showroom_name = in.nextLine();

        System.out.print("EMPLOYEE NAME: ");
        emp_name = in.nextLine();

        System.out.print("EMPLOYEE DEPARTMENT(SALES/SERVICE/HR/FINANCE/CLEANING): ");
        emp_department = in.nextLine();

        System.out.print("EMPLOYEE TYPEE(FULL TIME/PART TIME/CONTRACT/INTERN): ");
        emp_type = in.nextLine();

        System.out.print("EMPLOYEE SALARY:");
        emp_salary = in.nextInt();

        System.out.print("EMPLOYEE ADDRESS: ");
        emp_address = in.nextLine();

        System.out.print("EMPLOYEE AGE: ");
        emp_age = in.nextInt();

        System.out.print("EMPLOYEE PHONE NUMBER: ");
        emp_phone_no = in.nextLong();

        System.out.print("EMAIL ID: ");
        emp_email = in.nextLine();
        emp_email = in.nextLine();
    }
}
