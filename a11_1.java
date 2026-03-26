interface Operation {
    final Float PI=3.142f;

    public void volume(float r,float h);
}

class cylinder implements Operation{
    public void volume(float r,float h)
    {
        float vol=PI*r*r*h;
        System.out.println(vol);
    }
    public static void main(String[] args) {
        cylinder c=new cylinder();
        c.volume(3,5);
    }
}
