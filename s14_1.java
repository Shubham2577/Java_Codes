import java.util.*;
class zero extends Exception {
   public String toString()
    {
        return "number is 0";
    }
}

class s14_1{
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("enter the number::");
         int n=sc.nextInt();
         try {
            if(n==0)
            {
                throw new zero();
            }
            else{
                int flag=0;
                for(int i=2;i<n;i++)
                {
                    if(n%i==0)
                    {
                        flag=1; 

                    }
                }
                if(flag==0)
                System.out.println("Number is prime");

                else
                System.out.println("not prime");
            }
         } catch (Exception e) {
                    System.out.println(e);
         }

    }
   
}
