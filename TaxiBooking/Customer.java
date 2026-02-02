import java.util.*;
import static java.lang.System.out;
public class Customer {
    private static final Scanner sc = new Scanner(System.in);
    private static final Booking book = new Booking();
    public static void main(String[] args)
    {
        out.println("Welcome to Taxi Booking Application");
        while(true)
        {
            out.println("""
                There are certain option to proceed:
                1.Book the taxi
                2.view the list of taxis
                3.Exit
                """);
            out.println("Enter the chocie(1-3):");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice)
            {
                case 1:
                    book.getTaxi(sc);
                    break;
                case 2:
                    TaxiService.listTaxis();
                    break;
                case 3:
                    return;
                default:
                    out.println("You entered wrong choice.");


            }

        }

    }
}
