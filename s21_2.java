class emp{
    int id,sal;
    String name,dept;
    static int cnt=0;
    emp(){
        cnt++;
        displayCount();
    }

    emp(int id,int sal,String name,String dept)
    {
        this.id=id;
        this.sal=sal;
        this.name=name;
        this.dept=dept;
        cnt++;
        displayCount();
    }

    void displayCount()
    {
        System.out.println("object created"+cnt);
    }

    void displayData()
    {
        System.out.println(id+"\t"+name+"\t"+dept+"\t"+sal);

    }

    public static void main(String[] args) {
        emp e=new emp(1,200000,"dd","IT");
        emp e1=new emp(2,30000,"ss","sci");
        emp e3=new emp(3,23000,"ff","math");

        System.out.println("id\tname\tdept\tsal");
        e.displayData();
        e1.displayData();
        e3.displayData();
    }
}
