import java.util.*;

public class a3_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the limit: ");
        int n=sc.nextInt();
        String city[]=new String[n];
        System.out.println("Enter city names: ");
        for(int i=0;i<n;i++)
        {
            city[i]=sc.next();
        }
        String temp;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(city[i].compareTo(city[j])>0)
                {
                    temp=city[i];
                    city[i]=city[j];
                    city[j]=temp;
                }
            }
        }
        System.out.println("\nSorted Order: ");
        for(int i=0;i<n;i++)
        {
            System.out.println(city[i]);
        }
    }
}
