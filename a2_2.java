import java.util.Scanner;

class cricketPlayer {
    int inn,not_out,truns;
    String name;
    float bat_avg;

    cricketPlayer(String name,int inn,int not_out,int truns)
    {
        this.name=name;
        this.inn=inn;
        this.truns=truns;
        this.not_out=not_out;
        
    }

    static void avg(cricketPlayer ob[],int n)
    {
        
        for(int i=0;i<n;i++)
        {
            ob[i].bat_avg=ob[i].truns/ob[i].inn;
        }
    }

    static void sort(cricketPlayer ob[],int n)
    {
        cricketPlayer temp;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(ob[i].bat_avg>ob[j].bat_avg)
                {
                    temp=ob[i];
                    ob[i]=ob[j];
                    ob[j]=temp;
                }
            }
        }
    }

    void disp()
    {
       
        System.out.println(name+"\t"+inn+"\t"+not_out+"\t"+truns+"\t"+bat_avg);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the limit");
        int n=sc.nextInt();
        cricketPlayer ob[]=new cricketPlayer[n];
        System.out.println("enter the career of batsman::");
        for(int i=0;i<n;i++)
        {
           System.out.println("enter the name::");
           String name=sc.next();
           System.out.println("enter the innings::");
           int inn=sc.nextInt();
           System.out.println("enter the not out times::");
           int not_out=sc.nextInt();
           System.out.println("enter the total runs::");
           int truns=sc.nextInt();
            ob[i]=new cricketPlayer(name,inn,not_out,truns);
        }
        avg(ob,n);
        sort(ob,n);
         System.out.println("name\tinn\tnotOut\tRuns\tavg");
        for(int i=0;i<n;i++)
        {
            ob[i].disp();
        }
    }

}
