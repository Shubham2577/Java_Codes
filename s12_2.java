// Write a java program that works as a simple calculator. Use a grid layout to arrange buttons for
// the digits and for the +, -, *, % operations. Add a text field to display the result.

import java.awt.*;
import java.awt.event.*;

class slip12_2 extends Frame implements ActionListener {
    TextField t1;
    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0, badd, bsub, bdiv, bmul, bequal, bdot;

    int num1, num2;

    slip12_2() {
        setVisible(true);
        setTitle("Calculator");
        setSize(500, 500);
        setLayout(new FlowLayout());
        //setDefaultCloseOperation(Frame.EXIT_ON_CLOSE);

        t1 = new TextField(50);
        b1 = new Button("1");
        b2 = new Button("2");
        b3 = new Button("3");
        b4 = new Button("4");
        b5 = new Button("5");
        b6 = new Button("6");
        b7 = new Button("7");
        b8 = new Button("8");
        b9 = new Button("9");
        b0 = new Button("0");
        bdot = new Button(".");
        badd = new Button("+");
        bsub = new Button("-");
        bmul = new Button("*");
        bdiv = new Button("/");
        bequal = new Button("=");

        b1.setPreferredSize(new Dimension(50, 50));

        Panel p1 = new Panel(new GridLayout(4, 4, 10, 10));

        add(t1);
        p1.add(b1);
        p1.add(b2);
        p1.add(b3);
        p1.add(badd);
        p1.add(b4);
        p1.add(b5);
        p1.add(b6);
        p1.add(bsub);
        p1.add(b7);
        p1.add(b8);
        p1.add(b9);
        p1.add(bmul);
        p1.add(b0);
        p1.add(bdot);
        p1.add(bequal);
        p1.add(bdiv);
        add(p1);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b0.addActionListener(this);
        bdot.addActionListener(this);
        badd.addActionListener(this);
        bsub.addActionListener(this);
        bmul.addActionListener(this);
        bdiv.addActionListener(this);
        bequal.addActionListener(this);

    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == b1) {

            t1.setText(t1.getText() + "1");

        } else if (ae.getSource() == b2) {

            t1.setText(t1.getText() + "2");

        }
        if (ae.getSource() == b3) {

            t1.setText(t1.getText() + "3");

        } else if (ae.getSource() == b4) {

            t1.setText(t1.getText() + "4");

        }
        if (ae.getSource() == b5) {

            t1.setText(t1.getText() + "5");

        } else if (ae.getSource() == b6) {

            t1.setText(t1.getText() + "6");

        }
        if (ae.getSource() == b7) {

            t1.setText(t1.getText() + "7");

        } else if (ae.getSource() == b8) {

            t1.setText(t1.getText() + "8");

        }
        if (ae.getSource() == b9) {

            t1.setText(t1.getText() + "9");

        } else if (ae.getSource() == b0) {

            t1.setText(t1.getText() + "0");

        } else if (ae.getSource() == badd) {
            num1 = Integer.parseInt(t1.getText());
            t1.setText("");
        } else if (ae.getSource() == bequal) {
            num2 = Integer.parseInt(t1.getText());
            int result = num1 + num2;
            t1.setText("" + result);
        }

    }

    public static void main(String[] args) {
        slip12_2 ob = new slip12_2();
    }
}
