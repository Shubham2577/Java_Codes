 class college {
    int cno;
    String cname,caddr;

    college(int cno,String cname,String caddr)
    {
        this.cno=cno;
        this.cname=cname;
        this.caddr=caddr;
    }


}

class Dept extends college{
    int dno;
    String dname;

    Dept(int dno,String dname,int cno,String cname,String caddr)
    {
        super(cno,cname,caddr);
        this.dno=dno;
        this.dname=dname;
    }

    void disp()
    {
        System.out.println("cno\tcname\tcaddr\t\tdno\tdname");
        System.out.println(cno+"\t"+cname+"\t"+caddr+"\t"+dno+"\t"+dname);
    }
    public static void main(String[] args) {
        Dept ob=new Dept(101,"IT",11,"RBNB","Shrirmapur");
        ob.disp();

    }
}