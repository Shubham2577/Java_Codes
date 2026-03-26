 class sphere {
    void area(float r)
    {
        float area=4*3.14f*(r*r);
         System.out.println("area="+area);
        
    }
    void volume(float r)
    {
        float volume=(4/3)*3.14f*(r*r*r);
         System.out.println("volume="+volume);
    }
    public static void main(String[] args) {
        sphere sp=new sphere();
        sp.area(5);
        sp.volume(5);
       
    }
}
