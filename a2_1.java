public class a2_1 {
    public static void main(String[] args) {
        String Fname=args[0];
        String Lname=args[1];
        int height=Integer.parseInt(args[2]);
        int weight=Integer.parseInt(args[3]);

        float BMI=(float)weight/(float)(height*height);
        System.out.println("name="+Fname+" "+Lname);
        System.out.println("BMI="+BMI);
    }
}
