//import javax.swing.text.Utilities;
import java.util.Scanner;
public class Showroom implements Utilities {
    String Showroom_name;
    String Showroom_owner_name;

    String Showroom_address;
    int total_employees ;
    int total_car_in_stock;
    int total_sale_car ;

@Override
    public void get_details(){
        System.out.println("Showroom Name: " +Showroom_name);
        System.out.println("Showroom Owner Name: " +Showroom_owner_name);
        System.out.println("Showroom Address: " +Showroom_address);
        System.out.println("Total Employees: " +total_employees);
        System.out.println("Total Car In Stock: " +total_car_in_stock);
        System.out.println("Total Sale Car: " +total_sale_car);
    }

@Override
    public void set_details(){
        Scanner in = new Scanner(System.in);
        System.out.println("<========== *** ENTER SHOWROOM DETAILS *** ==========>");
        System.out.println();
        System.out.print("SHOWROOM NAME: ");
        Showroom_name = in.nextLine();

        System.out.print(("SHOWROOM ADDRESS: "));
        Showroom_address = in.nextLine();

        System.out.print("SHOWROOM OWNER NAME: ");
        Showroom_owner_name = in.nextLine();

        System.out.print("TOTAL NO OF EMPLOYEES: ");
        total_employees = in.nextInt();

        System.out.print("TOTAL CAR IN STOCK: ");
        total_car_in_stock = in.nextInt();

        System.out.print("TOTAL CAR SOLD: ");
        total_sale_car = in.nextInt();
    }
}
