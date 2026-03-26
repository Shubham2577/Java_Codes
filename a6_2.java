import java.util.*;
abstract class order{
    int id;
        String desc; 
    void acceptO()
     {
        

        Scanner sc=new Scanner(System.in);
        System.out.println("enter the id and desc");
        id=sc.nextInt();
        desc=sc.next();
     }
}

class purchaseOrder extends order{
   String cname;
    void acceptp()
    {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("enter cname");
        cname=sc.next();
    }

    void dispp()
    {
        System.out.println(id+"\t"+cname+"\t"+desc);
    }
}

class salesOrder extends order{
    String vname;  
    void  accepts()
        {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("enter vender name");
        vname=sc.next();
        }

        void disps()
        {
            System.out.println(id+"\t"+vname+"\t"+desc);
        }

        public static void main(String[] args) {
            salesOrder so=new salesOrder();
            salesOrder so1=new salesOrder();
            salesOrder so2=new salesOrder();

            purchaseOrder po=new purchaseOrder();
            purchaseOrder po1=new purchaseOrder();
            purchaseOrder po2=new purchaseOrder();

            so.acceptO();
            so.accepts();
             so1.acceptO();
            so1.accepts();
             so2.acceptO();
            so2.accepts();

            po.acceptO();
            po.acceptp();
            po1.acceptO();
            po1.acceptp();
            po2.acceptO();
            po2.acceptp();

            so.disps();
            so1.disps();
            so2.disps();

            po.dispp();
            po1.dispp();
            po2.dispp();
        }
}


