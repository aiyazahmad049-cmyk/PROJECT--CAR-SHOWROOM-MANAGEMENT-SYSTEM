import java.util.Scanner;
import java.lang.*;

interface Utilities {
    public void set_details();
    public void get_details();
}
 public class Main{
    static void main_menu(){

        System.out.println();
        System.out.println("<========== *** WELCOME TO SHOWROOM MANAGEMENT SYSTEM *** ==========>");
        System.out.println();
        System.out.println(" 1]. ADD SHOWROOMS \t\t\t  2]. ADD EMPLOYEES \t\t\t  3]. ADD CARS ");
        System.out.println();
        System.out.println(" 4]. GET SHOWROOM \t\t\t  5]. GET EMPLOYEES \t\t\t  6]. GET CARS ");
        System.out.println();
        System.out.println("<========== *** ENTER 0 TO EXIST *** ==========>");
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

     Showroom Showroom[] = new Showroom[5];
     Employees employees[] = new Employees[5];
     Car car[] = new Car[5];

     int car_counter = 0;
     int Showroom_counter = 0;
     int total_sale_car_counter = 0;
     int employees_counter = 0;
     int choice = 100;

    while (choice != 0){
        main_menu();
        choice = in.nextInt();
      while (choice != 9 && choice !=0 ){
          switch (choice){
              case 1:
                  Showroom[Showroom_counter] = new Showroom();
                  Showroom[Showroom_counter].set_details();
                  Showroom_counter++;
                  System.out.println();
                  System.out.println(" 1]. ADD NEW SHOWROOM");
                  System.out.println(" 9]. GO BACK TO MAIN MENU ");
                  choice = in.nextInt();
                  break;
              case 2:
                  employees[employees_counter] = new Employees();
                  employees[employees_counter].set_details();
                  employees_counter++;
                  System.out.println();
                  System.out.println(" 2]. ADD NEW EMPLOYEE ");
                  System.out.println(" 9]. GO BACK TO MAIN MENU ");
                  choice = in.nextInt();
                  break;
              case 3:
                  car[car_counter] = new Car();
                  car[car_counter].set_details();
                  car_counter++;
                  System.out.println();
                  System.out.println(" 3]. ADD NEW CAR ");
                  System.out.println(" 9]. GO BACK TO MAIN MENU ");
                  choice = in.nextInt();
                  break;
              case 4:
                  for (int i = 0; i < Showroom_counter; i++) {
                      Showroom[i].get_details();
                      System.out.println();
                      System.out.println();
                  }
                  System.out.println();
                  System.out.println(" 9]. GO BACK TO MAIN MENU ");
                  System.out.println(" 0]. EXIE ");
                  choice = in.nextInt();
                  break;
              case 5:
                  for (int i = 0; i < employees_counter; i++) {
                      employees[i].get_details();
                      System.out.println();
                      System.out.println();
                  }
                  System.out.println();
                  System.out.println(" 9]. GO BACK TO MAIN MENU ");
                  System.out.println(" 0]. EXIE ");
                  choice = in.nextInt();
                  break;
              case 6:
                  for (int i = 0; i < car_counter; i++) {
                      car[i].get_details();
                      System.out.println();
                      System.out.println();
                  }
                  System.out.println();
                  System.out.println(" 9]. GO BACK TO MAIN MENU ");
                  System.out.println(" 0]. EXIE ");
                  choice = in.nextInt();
                  break;
              default:
                  System.out.println(" ENTER VALID CHOICE ");

          }
      }
    }

    }

}
