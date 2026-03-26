import java.util.*;
class date extends Exception {
    public String toString(){
        return "Invalid Date";
    }
}

class iDate{

        void check()
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the day");
            int dd=sc.nextInt();
            System.out.println("enter the month");
            int mm=sc.nextInt();
            System.out.println("enter the Year");
            int yy=sc.nextInt();

            try{
                if(dd<1 && dd>31)
                {
                    throw new date();
                }
                if(mm>12)
                {
                    throw new date();
                }
                if(yy<1900 && yy>2030)
                {
                    throw new date();
                }

            }catch(date
             e)
            {
                System.out.println(e);
            }
        }

}

class s21_1{
    public static void main(String[] args) {
        iDate dt=new iDate();
            dt.check();
    }
            
}
