package ButtonTest;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class frame extends JFrame{
    
    JPanel panel1 = new JPanel();
    JPanel panel2 = new JPanel();
    JButton button = new JButton("Next");
    JButton button2 = new JButton("Previous");
    CardLayout cardLayout = new CardLayout();
    Container con = this.getContentPane();

    frame(){

        //MYFrame
        MouseListener mouseListener = new MouseListener();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(new Dimension(500, 500));
        this.setResizable(false);
        this.setLayout(cardLayout);


        //HomePanelé
        panel1.setBounds(0, 50, 500, 500);
        panel1.setBackground(Color.BLACK);
        button.addMouseListener(mouseListener);
        panel1.add(button);

        //GamePanel
        panel2.setBounds(0,0,500,500);
        panel2.setBackground(Color.magenta);
        button2.addMouseListener(mouseListener);
        panel2.add(button2);

        //MyFrame
        this.add("panel1",panel1);
        this.add("panel2",panel2);
        this.setVisible(true);

    }
    /*
     * 
     public void changePanel(){
         this.remove(panel1);
         this.add(panel2);
         repaint();
        }
        */

    private class MouseListener extends MouseAdapter{

        public void mouseClicked(MouseEvent e){
            if(e.getSource()==button){
                cardLayout.show(con, "panel2");
            }
            else if(e.getSource()==button2){
                cardLayout.show(con,"panel1");
            }
        }
    }
}
