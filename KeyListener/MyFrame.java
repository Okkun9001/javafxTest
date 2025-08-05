package KeyListener;

import javax.swing.*;
import java.awt.Color;
import java.awt.event.*;

public class MyFrame extends JFrame implements KeyListener{

    JLabel label;
    ImageIcon mc = new ImageIcon("C:\\Users\\marsc\\OneDrive\\Dokumentumok\\GAME\\New Sprites\\MC-2t.png");

    MyFrame(){
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setSize(500, 500);
        this.addKeyListener(this);

        label = new JLabel();
        label.setBounds(0, 0, 100, 100);
        //label.setBackground(Color.red);
        //label.setOpaque(true);
        label.setIcon(mc);
        this.getContentPane().setBackground(Color.DARK_GRAY);
        this.add(label);
        this.setVisible(true);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // keyTyped = Invoked when a key is typed. Uses KeyChar, char output

        switch(e.getKeyChar()){
            case 'a': label.setLocation(label.getX()-5, label.getY());
            break;
            case 'w':label.setLocation(label.getX(), label.getY()-5);
            break;
            case 's':label.setLocation(label.getX(), label.getY()+5);
            break;
            case 'd':label.setLocation(label.getX()+5, label.getY());
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // keyPressed = Invoked when a physical key is pressed down. Uses KeyCode, int output

        switch(e.getKeyCode()){
            case 37: label.setLocation(label.getX()-5, label.getY());
            break;
            case 38:label.setLocation(label.getX(), label.getY()-5);
            break;
            case 40:label.setLocation(label.getX(), label.getY()+5);
            break;
            case 39:label.setLocation(label.getX()+5, label.getY());
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // keyReleased = called when a button is released
        System.out.println("You released key char: " + e.getKeyChar()); //diff between lower and upper case
        System.out.println("You released key code: " + e.getKeyCode()); //no diff between LOWER and UPPER
    }
    
}
