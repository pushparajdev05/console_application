import java.util.*;
import static java.lang.System.out;
public class TaxiService {

    private static final int FirstCharge= 100; //rupees
    private static final int laterCharge = 10; //rupees
    private static final int distance = 15; //kilometers
    private static final int duration = 60; //minutes
    private static final List<Integer> Availability = new ArrayList<>(); //Available taxi
    private static final Map<Character,Integer> routes = new HashMap<>(); // Routes for Linear way
    private static final Map<Integer,Taxi> taxis = new HashMap<>(); // Taxi details
    TaxiService() {
        //routes
        routes.put('A',1);
        routes.put('B',2);
        routes.put('C',3);
        routes.put('D',4);
        routes.put('E',5);

        //taxis
        taxis.put(1,new Taxi());
//        taxis.get(1).addDetails(new Details(1,9,10,'A','B',100));
//        taxis.get(1).totalEarnings = 100;

        taxis.put(2,new Taxi());
//        taxis.get(2).addDetails(new Details(2,4,6,'B','D',200));
//        taxis.get(2).totalEarnings = 200;

        taxis.put(3,new Taxi());
//        taxis.get(3).addDetails(new Details(3,6,9,'A','D',400));
//        taxis.get(3).totalEarnings = 400;

        taxis.put(4,new Taxi());
//        taxis.get(4).addDetails(new Details(4,9,11,'A','C',300));
//        taxis.get(4).totalEarnings = 300;



        //available taxis
        Availability.addAll(Arrays.asList(1,2,3,4));

    }
    private static class Taxi
    {
        int totalEarnings;
        List<Details> detailsList = new ArrayList<>();

        void addDetails(Details details)
        {
            this.detailsList.add(details);
        }
    }

    private static class Details
    {
        int customerID,pickupTime,dropTime,amount;
        char pickupPoint,dropPoint;
        Details(int customerID,
                int pickupTime,int dropTime,
                char pickupPoint,char dropPoint,int amount)
        {
            this.customerID =  customerID;
            this.pickupTime = pickupTime;
            this.dropTime = dropTime;
            this.amount = amount;
            this.pickupPoint = pickupPoint;
            this.dropPoint = dropPoint;
        }

    }

    public static void listTaxis()
    {
        out.println("Taxi Booking Details:");
        for(Map.Entry<Integer,Taxi> entry: taxis.entrySet())
        {
            Taxi curTaxi = entry.getValue();
            out.printf("\nTaxi Number - %d \t Total Earning: %d\n",entry.getKey(),curTaxi.totalEarnings);
            out.printf("%-15s %-15s %-15s %-15s %-15s %-15s\n",
                    "CustomerID","PickUp Point","Drop Point","Pickup Time",
                    "Drop Time","Amount");
            for(Details d : curTaxi.detailsList)
            {
                out.printf("%-15d %-15c %-15c %-15d %-15d %-15d\n",
                        d.customerID,d.pickupPoint,d.dropPoint,d.pickupTime,d.dropTime,d.amount);
            }

        }
    }

    public void bookTaxi(int customerID, char pickupPoint,char dropPoint, int pickupTime)
    {

        int nearTaxi = availableTaxi(pickupPoint, pickupTime);
        if(nearTaxi > 0 )
        {
            int difference = Math.abs(routes.get(pickupPoint)-routes.get(dropPoint));
            int amount =TaxiService.FirstCharge;
            int dropTime = pickupTime + (TaxiService.duration * difference) / 60;
            int distance = TaxiService.distance *  difference - 5;
            amount += (distance/5) * TaxiService.laterCharge;
            out.println("taxi booked successfully" + difference + " " + " "+ dropTime + " "+ amount);
            taxis.get(nearTaxi).totalEarnings += amount;
            taxis.get(nearTaxi).addDetails(new Details(customerID,pickupTime,dropTime,pickupPoint,dropPoint,amount));
        }
        else
        {
            out.println("there is no taxi available so booking rejected");
        }

    }
    int availableTaxi(char pickupPoint, int pickupTime)
    {
        if(!Availability.isEmpty())
        {
            int t= Availability.getLast();
            Availability.removeLast();
            return t;
        }
        else {
            int nearest = -1;
            int smallDif = Integer.MAX_VALUE;
            for(Map.Entry<Integer,Taxi> entry: taxis.entrySet())
            {
                Taxi curTaxi = entry.getValue();
                char curpoint = curTaxi.detailsList.getLast().dropPoint;
                int difference = Math.abs(routes.get(pickupPoint) - routes.get(curpoint) );
                if(difference < smallDif && pickupTime >= curTaxi.detailsList.getLast().dropTime)
                {
                    smallDif = difference;
                    nearest = entry.getKey();
                }
                else if(difference == smallDif && pickupTime >= curTaxi.detailsList.getLast().dropTime)
                {
                    if(taxis.get(nearest).totalEarnings > taxis.get(entry.getKey()).totalEarnings)
                    {
                        nearest = entry.getKey();

                    }
                }
            }
            return nearest;

        }
    }


}
