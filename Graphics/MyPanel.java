package Graphics;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class MyPanel extends JPanel{

    Image image;

    MyPanel(){

        image = new ImageIcon("C:\\Users\\marsc\\OneDrive\\Dokumentumok\\GAME\\New Sprites\\MC-2t.png").getImage();
        this.setPreferredSize(new Dimension(500, 500));
    }

    public void paint(Graphics g){
        
        Graphics2D g2D = (Graphics2D) g;

        g2D.setPaint(Color.BLUE);
        g2D.setStroke(new BasicStroke(5));
        //g2D.drawLine(0,0,500,500);

        g2D.drawRect(50, 50, 400, 400);
        g2D.setPaint(Color.pink);
        g2D.fillRect(100, 100, 300, 300);

        g2D.setPaint(Color.yellow);
        g2D.drawOval(100, 100, 300, 300);
        g2D.setPaint(Color.green);
        g2D.fillOval(101, 101, 298, 298);

        g2D.setPaint(Color.red);
        g2D.fillArc(110, 110, 280, 280, 0, 180);
        g2D.setPaint(Color.white);
        g2D.fillArc(110, 110, 280, 280, 180, 180);

        g2D.setPaint(Color.black);
        g2D.setFont(new Font("Noganas Regular",Font.PLAIN,20));
        g2D.drawString("You are a winner",180,90);

        g2D.drawImage(image, 234, 218, null);

    }
    
}
