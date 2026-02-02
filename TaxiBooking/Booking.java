import java.util.*;
import static java.lang.System.out;
public class Booking {
    private static final TaxiService taxiService = new TaxiService();
    public void getTaxi(Scanner sc)
    {
        out.println("Enter Customer ID:");
        int CustomerID = sc.nextInt();
        sc.nextLine();

        out.println("Enter Pick up Point:");
        char pickupPoint = sc.next().toUpperCase().charAt(0);

        out.println("Enter Drop Point:");
        char DropPoint = sc.next().toUpperCase().charAt(0);

        out.println("Enter Pick up Time:");
        int  pickupTime = sc.nextInt();

        taxiService.bookTaxi(CustomerID,pickupPoint,DropPoint,pickupTime);

    }
}
