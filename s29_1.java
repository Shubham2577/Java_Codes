import java.util.*;

class customer{
    int cno,cont;
     String cname,caddr;
    void accept(int cno,int cont,String cname,String caddr)
    {
        this.cno=cno;
        this.cont=cont;
        this.cname=cname;
        this.caddr=caddr;
    
    }
    void disp()
    {
        System.out.println("cno\tcont\tcname\tcaddr");
        System.out.println(cno+"\t"+cont+"\t"+cname+"\t"+caddr);
    }

}

public class s29_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the limit::");
        int n=sc.nextInt();
        customer ob[]=new customer[n];
        for(int i=0;i<n;i++)
        {
            ob[i]=new customer();
             System.out.println("enter the cno cname cont caddr");
             int cont=sc.nextInt();
             int cno=sc.nextInt();
             String caddr=sc.next();
             String cname=sc.next();

            ob[i].accept(cno,cont,cname,caddr);
           
        }
          System.out.println("enter the cont to search::");
        int i, x=sc.nextInt();
        for(i=0;i<n;i++)
        {
            
            if(ob[i].cont==x)
                {
                  
                    ob[i].disp();
                   
                }
                
        }
    }
}
