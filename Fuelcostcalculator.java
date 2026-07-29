import java.util.Scanner;
 
public class Fuelcostcalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        System.out.println("This program calculates the fuel cost per 100 miles");
        System.out.println("and how far your car can go on a full tank of gas.");
 
        System.out.print("Enter the number of gallons of gas in the tank (floating-point number): ");
        double gallonsInTank = scanner.nextDouble();
 
        System.out.print("Enter the fuel efficiency in miles per gallon (floating-point number): ");
        double milesPerGallon = scanner.nextDouble();
 
        System.out.print("Enter the price of gas per gallon (floating-point number): ");
        double pricePerGallon = scanner.nextDouble();
 
        double costPer100Miles = (100 / milesPerGallon) * pricePerGallon;
        double fullTankRangeMiles = gallonsInTank * milesPerGallon;
 
        System.out.printf("Cost per 100 miles: $%.2f%n", costPer100Miles);
        System.out.printf("Distance on a full tank of gas: %.0f miles%n", fullTankRangeMiles);
 
        scanner.close();
    }
}
 

