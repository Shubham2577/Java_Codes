import java.awt.*;
import java.awt.event.*;
public class a8_2 extends Frame implements MouseListener,MouseMotionListener {
    TextField t1;
    a8_2()
    {
        setVisible(true);
        setSize(500,500);
        setLayout(null);

        t1=new TextField();
        t1.setBounds(50,50,100,30);
        add(t1);
        addMouseListener(this);
        addMouseMotionListener(this);
    }

   public void mousePressed(MouseEvent me)
    {

    }
   public void mouseReleased(MouseEvent me)
    {

    }
   public void mouseEntered(MouseEvent me)
    {

    }
    public void mouseExited(MouseEvent me)
    {

    }
   public void mouseDragged(MouseEvent me)
    {

    }
    public void mouseMoved(MouseEvent me)
    {
        int x,y;
        x=me.getX();
        y=me.getY();
        t1.setText("x="+x+"y="+y);
    }
   public void mouseClicked(MouseEvent me)
    {
        int x,y;
        x=me.getX();
        y=me.getY();
        t1.setText("x="+x+"y="+y);
    }

    public static void main(String[] args) {
        a8_2 n=new a8_2();
    }
}
