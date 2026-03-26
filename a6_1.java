class emp{
    int id,sal;
    String name,dest;

    emp(int id,int sal,String name,String dest)
    {
        this.id=id;
        this.name=name;
        this.sal=sal;
        this.dest=dest;
    }
     public String toString()
        {
            return id+"\t"+name+"\t"+sal+"\t"+dest;
        }
    public static void main(String[] args) {
        emp e=new emp(1,2000,"aa","worker");
        System.out.println(e);

       
    }
}
