package modules;

import java.security.MessageDigest;
import java.util.*;
import static java.lang.System.out;

//user Entity


public class ProfileService {
    Map<String,User> profiles = new HashMap<>();

    public static class User{
        String uname;
        String password;
        public String role;
    }
    //Password Encryption
    private String passwordEncrypt(String pwd)
    {
        try{
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(pwd.getBytes());
            StringBuilder sb = new StringBuilder();
            for(byte b:bytes)
            {
                sb.append(String.format("%02x",b));
            }
            return sb.toString();
        }
        catch(Exception e)
        {
            return null;
        }
    }

    //Password Validation
    private boolean passwordValidation(String pwd)
    {
            if(!pwd.matches(".*[A-Z].*"))
            {
                out.println("Password must have least one uppercase.");
                return false;
            }
            else if(!pwd.matches(".*[a-z].*"))
            {
                out.println("Password must have least one lowercase.");
                return false;
            }
            else if(!pwd.matches(".*[0-9].*"))
            {
                out.println("Password must have least one digit.");
                return false;
            }
            else if(!pwd.matches(".*[^A-Za-z0-9\\s].*"))
            {
                out.println("Password must have least one special character.");
                return false;
            }
            else if(pwd.matches(".*\\s.*"))
            {
                out.println("password must not contain spaces.");
                return false;

            }
            return true;
    }

    //modules.User login
    public User login(Scanner sc)
    {
        while(true)
        {
            System.out.println("Enter Username:");
            String uname = sc.nextLine();

            System.out.println("Enter Password :");
            String password = sc.nextLine();

            if(uname !=null && password != null)
            {
                if(this.profiles.containsKey(uname))
                {
                    String EncryptedPassword = passwordEncrypt(password);
                    User user = this.profiles.get(uname);
                    if(user.password.equals(EncryptedPassword))
                    {
                        System.out.println("you logged in. we redirect to Menu Driven Dashboard.");
                        return user;
                    }
                    else {
                        System.out.println("you Entered Wrong Password.");
                    }
                }
                else
                {
                    System.out.println("Username not found");
                }
            }
        }

    }

    // user registration
    public User register(Scanner sc)
    {
        boolean passValidated = false;
        out.println("Enter Username : ");
        String uname = sc.nextLine();

        out.println("Enter Role(Seller,Buyer)");
        String role = sc.nextLine().toLowerCase();

        String password="";
        while(!passValidated)
        {
            out.println("Enter Password :");
            password = sc.nextLine();
            passValidated = passwordValidation(password);
        }

        String EncryptedPassword = passwordEncrypt(password);

        User user = new User();
        user.uname = uname;
        user.password = EncryptedPassword;
        user.role= role;
        this.profiles.put(uname,user);
        return user;
    }
}
