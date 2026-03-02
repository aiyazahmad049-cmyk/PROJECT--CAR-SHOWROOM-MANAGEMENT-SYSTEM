//import javax.swing.text.Utilities;
import java.util.Scanner;
public class Car extends Showroom implements  Utilities {
    String car_name;
    String car_color;
    String car_fuel_type;
    String car_type;
    String car_transmission;
    int car_price;

 @Override 
    public void get_details(){
        System.out.println("NAME: " +car_name);
        System.out.println("COLOR: " +car_color);
        System.out.println("FUEL TYPE: " +car_fuel_type);
        System.out.println("PRICE: " +car_price);
        System.out.println("CAR TYPE: " +car_type);
        System.out.println("TRANSMISSION: " +car_transmission);
    }

   @Override
    public void set_details(){
        Scanner in = new Scanner(System.in);
        System.out.println("<========== *** ENTERN CAR DETAILS *** ==========>");
        System.out.println();

        System.out.print("CAR NAME: ");
        car_name = in.nextLine();

        System.out.print(("CAR COLOR: "));
        car_color = in.nextLine();

        System.out.print("CAR FUEL TYPE (PETROL/ DIESEL): ");
        car_fuel_type = in.nextLine();

        System.out.print("CAR PRICE: ");
        car_price = in.nextInt();

        System.out.print("CAR TYPE (SEDAN/SUV/HATCHBACK/MUV): ");
        car_type = in.nextLine();

        System.out.print("TRANSMISSION TYPE (AUTOMATIC/MANUAL): ");
        car_transmission = in.nextLine();
        total_car_in_stock ++;
    }
}
