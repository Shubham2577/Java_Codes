import java.util.*;
public class a11_2 extends Exception {
    public String toString()
    {
        return "wrong!invalid Password";
    }
    
}
class user{
    void check()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the username");
        String name=sc.next();
        System.out.println("enter the password");
        String pass=sc.next();

        try {
            if(!name.equals(pass))
            {
                throw new a11_2();
            }
            else{
                System.out.println("name="+name);
            }

        } catch (a11_2 e) {
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        user ob=new user();
        ob.check();
    }
}
