// use display method of the abstract class in every following case

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int choice; String userString; int userInt;
        List<Vehicle> rentedVehicles = new ArrayList<>();
        Vehicle newVehicle;
        try {
            do {
                System.out.println("Vehicle Rental System. choose");
                System.out.println("1. Rent a Car\n2. Rent a Bike\n3. Rent a Truck\n4. View Rented Vehicles\n5. Exit");
                choice = s.nextInt(); s.nextLine();
                switch (choice){
                    case 1:
                        System.out.print("Enter Car Model: ");
                        userString = s.nextLine();
                        System.out.print("Enter Rental Days: ");
                        userInt = s.nextInt(); s.nextLine();
                        newVehicle = new Car(userString,userInt);
                        rentedVehicles.add(newVehicle);
                        break;
                    case 2:
                        System.out.print("Enter Bike Brand: ");
                        userString = s.nextLine();
                        System.out.print("Enter Rental Hours: ");
                        userInt = s.nextInt(); s.nextLine();
                        newVehicle = new Bike(userString,userInt);
                        rentedVehicles.add(newVehicle);
                        break;
                    case 3:
                        System.out.print("Enter Truck Type: ");
                        userString = s.nextLine();
                        System.out.print("Enter Rental Weeks: ");
                        userInt = s.nextInt(); s.nextLine();
                        newVehicle = new Truck(userString,userInt);
                        rentedVehicles.add(newVehicle);
                        break;
                    case 4:
                        for(int i =0; i < rentedVehicles.size();i++){
                            rentedVehicles.get(i).displayDetails();
                        } break;

                }
            } while (choice != 5);
            System.out.print("Thank you!");

        }catch (Exception e){}





    }
}
