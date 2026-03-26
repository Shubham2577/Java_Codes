@FunctionalInterface
interface CC{
   public void cube(int n);

}
class a10_1 implements CC {
    public void cube(int n)
    {
        double cb=n*n*n;
        System.out.println(cb);
    }
    public static void main(String[] args) {
        a10_1 a=new a10_1();
        a.cube(5);
    }
    
}
