import modules.*;
import modules.ProfileService.User;
import java.util.*;
import static java.lang.System.out;


public class MainApplication {
    private static final Scanner sc = new Scanner(System.in);
    private static final ProfileService profile = new ProfileService();
    private static final InventoryService inventory = new InventoryService();
    private static final OrderCart cart = new OrderCart();
    public static void main(String[] args)
    {
//        boolean loggedIn = false;
//        boolean breaks = true;
        //modules
        out.println("Welcome to Super Store:");
        while(true)
        {
            out.println("If you are new user, do registration or else login with credentials");
            out.println("choices:\n1.Registration\n2.login\n3.exit");
            out.println("Enter your choice(1-3):");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice)
            {
                case 1:
                    User registeredUser = profile.register(sc);
                    proceed(registeredUser);
                    break;
                case 2:
                    User loggedInUser =profile.login(sc);
                    proceed(loggedInUser);
                    break;
                case 3:
                    return;
                default:
                    out.println("You entered wrong choice.");
            }
        }


    }

    private static void proceed(User user)
    {
        String role = user.role;
        while(true)
        {
            if("buyer".equals(role))
            {
                out.println("""
                        choices are:
                        1.View list of products
                        2.Place order
                        3.Log out""");
                out.println("Enter your choice:");
                int choice = sc.nextInt();

                switch(choice)
                {
                    case 1:
                        InventoryService.listAllProducts();
                        break;
                    case 2:
                        cart.addToCart(sc,inventory.getInventory());
                        break;
                    case 3:
                        return;
                    default:
                        out.println("you Entered Wrong Choice.");

                }
            }
            else {
                out.println("""
                        choices are:
                        1.View your list of products
                        2.AddItem
                        3.UpdateItem
                        4.DeleteItem
                        5.Log out""");
                out.println("Enter your choice:");
                int choice = sc.nextInt();
                sc.nextLine();
                switch(choice)
                {
                    case 1:
                        inventory.listInventory(user);
                        break;
                    case 2:
                        inventory.addItem(sc,user);
                        break;

                    case 3:
                        inventory.updateItem(sc,user);
                        break;

                    case 4:
                        inventory.deleteItem(sc,user);
                        break;

                    case 5:
                        return;

                    default:
                        out.println("you Entered Wrong Choice.");


                }
            }

        }
    }
}

