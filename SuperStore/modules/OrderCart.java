package modules;

import java.util.*;
import static java.lang.System.out;
import modules.InventoryService.Product;
public class OrderCart {
    Map<Integer,Integer> cart = new HashMap<>();
    public void addToCart(Scanner sc,Collection<Map<Integer, Product>> inv)
    {
        while(true)
        {
            boolean productFound = false;
            out.println("""
                    which one you want to choose proceed:
                    1. add the product cart
                    2. buy and make payment
                    3. exit.""");
            out.println("Enter your choice(1-3)");
            switch(sc.nextInt())
            {
                case 1:
                    break;
                case 2:
                    if(!this.cart.isEmpty())
                    {
                        buyItem(inv);
                        return;
                    }
                    else
                    {
                        out.println("there is no item to buy");
                        continue;
                    }
                case 3:
                    return;
                default:
                    System.out.println("you Entered wrong choice.");
            }
            out.println("Enter Product ID:" );
            int id = sc.nextInt();
            out.println("Enter Quantity:");
            int quantity = sc.nextInt();
            for(Map<Integer, Product> productList: inv)
            {
                if(productList.containsKey(id))
                {
                    productFound = true;
                    Product product = productList.get(id);
                    if(quantity <= product.quantity)
                    {
                        cart.put(id,quantity);
                        out.println("Successfully added to cart.");

                    }
                    else
                    {
                        out.println("Not Enough Stock For The Product.");
                    }
                    break;
                }
            }
            if(!productFound)
            {
                out.println("product Not Found.");
            }


        }


    }

    public void buyItem(Collection<Map<Integer,Product>> inv)
    {
        double total= 0;
        for(Map.Entry<Integer,Integer> cartPd : this.cart.entrySet())
        {

            int pdID = cartPd.getKey();
            int cartPdQuantity = cartPd.getValue();
            Product pd=null;
            for(Map<Integer,Product> sellerProduct : inv)
            {
                if(sellerProduct.containsKey(pdID))
                {
                    pd = sellerProduct.get(pdID);
                    break;
                }
            }
            total += (cartPdQuantity * pd.price);
            pd.quantity -= cartPdQuantity;

        }
        PaymentMethod pm = new PaymentMethod();
        pm.makePayment((int)total);
        this.cart.clear();
    }
}
