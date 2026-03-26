public class a1_1 {
    public static void main(String[] args) {
        int n = args.length,prime;

        for(int i=0;i<n;i++)
        {
            int k=Integer.parseInt(args[i]);
            prime=0;
            for(int j=2;j<k;j++)
            {
                if(k%j==0)
                {
                    prime=1;
                }
            }
            if(prime!=1)
            {
                System.out.println(k+"");
            }
        }
        
    }
}
