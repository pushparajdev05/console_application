package modules;

import java.util.*;

//import static java.lang.System.in;
import static java.lang.System.out;
import static modules.ProfileService.User;

public class InventoryService {
    private final static Map<String,Map<Integer, Product>> inventory= new HashMap<>();
    public InventoryService() {
//        inventory.put("pushparaj",new HashMap<>());
//        inventory.get("pushparaj").put(4586,new Product(4586,"apples",65,25));
//        inventory.get("pushparaj").put(4583,new Product(4583,"orange",65,25));
//        inventory.put("raju",new HashMap<>());
//        inventory.get("raju").put(5583,new Product(5583,"straw berry",65,25));
//        inventory.get("raju").put(5586,new Product(5586,"cashew",65,25));
    }
    public static class Product
    {
        int id;
        String name;
        int quantity;
        double price;
        Product(int id,String name,int quantity,double price)
        {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }
    }
    //get inventory
    public Collection<Map<Integer, Product>> getInventory()
    {
        return inventory.values();
    }

    //adding Product to inventory
    public void addItem(Scanner sc,User user)
    {
        out.println("Enter Product ID:");
        int productId = sc.nextInt();
        sc.nextLine();

        out.println("Enter Product Name:");
        String productName = sc.nextLine();

        out.println("Enter Product Quantity:");
        int productQuantity = sc.nextInt();
        sc.nextLine();

        out.println("Enter Product Price:");
        double price = sc.nextDouble();
        if(inventory.containsKey(user.uname))
        {
            Map<Integer, Product> sellerProduct =inventory.get(user.uname);
            sellerProduct.put(productId,new Product(productId,productName,productQuantity,price));
        }
        else {
            Map<Integer,Product> sellerProduct = new HashMap<>();
            sellerProduct.put(productId,new Product(productId,productName,productQuantity,price));
            inventory.put(user.uname,sellerProduct);
        }
        out.println("Product Successfully Added!");
    }

    //updating product details to inventory
    public void updateItem(Scanner sc,User user)
    {
        out.println("Enter Product ID:");
        int id = sc.nextInt();
        sc.nextLine();
        if(!inventory.containsKey(user.uname))
        {
            out.println("Product Not Found");
            return;
        }
        Map<Integer, Product> sellerProduct =inventory.get(user.uname);
        if(sellerProduct.containsKey(id))
        {
            Product product = sellerProduct.get(id);
            while(true)
            {
                out.println("""
                        which one you want to update:
                        1.Product Name
                        2.Product Quantity
                        3.product price
                        4.quit""");
                out.println("Enter your choice(1-4):");
                int choice = sc.nextInt();
                sc.nextLine();
                switch(choice)
                {
                    case 1:
                        out.println("Enter updated Name:");
                        product.name = sc.nextLine();
                        break;
                    case 2:
                        out.println("Enter updated quantity:");
                        product.quantity = sc.nextInt();
                        sc.nextLine();
                        break;
                    case 3:
                        out.println("Enter updated Price:");
                        product.price = sc.nextInt();
                        sc.nextLine();
                        break;
                    case 4:
                        return;

                    default:

                }
            }


        }
        else {
            out.println("Product Not Found");
        }
    }

    //deleting Product from inventory
    public void deleteItem(Scanner sc,User user)
    {
        out.println("Enter Product ID:");
        int id = sc.nextInt();
        sc.nextLine();
        if(!inventory.containsKey(user.uname))
        {
            out.println("Product Not Found");
            return;
        }
        Map<Integer, Product> sellerProduct =inventory.get(user.uname);
        if(sellerProduct.containsKey(id))
        {
            sellerProduct.remove(id);
            out.println("Successfully Deleted Product");
        }
        else
        {
            out.println("Product Not Found:");
        }
    }

    //list inventory of seller
    public void listInventory(User user)
    {
        out.printf("%1$-15s \t %2$-15s \t %3$-15s%n \t %4$-15s%n","Product ID","Product Name","Quantity","Price");
        if(inventory.containsKey(user.uname))
        {
            Map<Integer, Product> sellerProduct =inventory.get(user.uname);
            for(Map.Entry<Integer,Product> entry: sellerProduct.entrySet())
            {
                out.printf("%1$-15s \t %2$-15s \t %3$-15s%n \t %4$-15s%n", entry.getKey(),
                        entry.getValue().name,entry.getValue().quantity,entry.getValue().price);
            }
        }
        else
        {
            out.println("there is no products to list out");
        }

    }
    public static void listAllProducts()
    {
        out.printf("%1$-15s \t %2$-15s \t %3$-15s%n \t %4$-15s%n","Product ID","Product Name","Quantity","Price");

        for(Map<Integer, Product> productList : inventory.values())
        {
            for(Map.Entry<Integer,Product> entry: productList.entrySet())
            {
                out.printf("%1$-15s \t %2$-15s \t %3$-15s%n \t %4$-15s%n", entry.getKey(),
                        entry.getValue().name,entry.getValue().quantity,entry.getValue().price);

            }
        }
    }
}
