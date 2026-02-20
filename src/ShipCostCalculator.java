import java.util.Scanner;

public class ShipCostCalculator {
    public static void main(String[] args) {

        // create Scanner
        Scanner in = new Scanner(System.in);

        // ask user for item price
        System.out.print("Enter the item price: ");
        double price = in.nextDouble();

        // if price >= 100 then shipping is 0
        // else shipping is 2% of price
        double shipping;
        if (price >= 100) {
            shipping = 0;
        } else {
            shipping = price * 0.02;
        }

        // compute total price
        double total = price + shipping;

        // display shipping and total
        System.out.println("Shipping cost: $" + shipping);
        System.out.println("Total price: $" + total);
    }
}