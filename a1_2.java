import java.util.*;
abstract class staff
{
    protected int id;
    protected String name;

    staff(int id,String name)
    {
        this.id=id;
        this.name=name;
    }
}

class officeStaff extends staff
{
    String dept;
    officeStaff(int id,String name,String dept)
    {
        super(id,name);
        this.dept=dept;
    }
    void disp()
    {
        
        System.out.println(id+"\t"+name+"\t"+dept);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("entr the limit:");
        int n=sc.nextInt();
        officeStaff ob[]=new officeStaff[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("enter the id:");
            int id=sc.nextInt();
             System.out.println("enter hte name::");
             String name=sc.next();
              System.out.println("enter the Department:");
              String dept=sc.next();
             ob[i]=new officeStaff(id,name,dept);
        }
        System.out.println("id\tname\tdepartment");
        for(int i=0;i<n;i++)
        {
            ob[i].disp();
        }
    }
}
