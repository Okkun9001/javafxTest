import javax.swing.ImageIcon;
import javax.swing.JOptionPane;


public class DialogBox {
    public static void main(String[] args){
        //JOptionPane = pop up a standard dialog box that prompts user for a value or informs them of something

        /*
        JOptionPane.showMessageDialog(null, "This is some useless info", "Title",JOptionPane.PLAIN_MESSAGE);
        JOptionPane.showMessageDialog(null, "This is some useless info", "Title",JOptionPane.INFORMATION_MESSAGE);
        JOptionPane.showMessageDialog(null, "This is some useless info", "Title",JOptionPane.QUESTION_MESSAGE);
        JOptionPane.showMessageDialog(null, "This is some useless info", "Title",JOptionPane.WARNING_MESSAGE);
        JOptionPane.showMessageDialog(null, "This is some useless info", "Title",JOptionPane.ERROR_MESSAGE);
        */

        //this returns 2,1,0
        //int answer = JOptionPane.showConfirmDialog(null, "bro do you even code?", "My title", JOptionPane.YES_NO_CANCEL_OPTION);
    
        //String name = JOptionPane.showInputDialog("What is your name?");

        String[] responses = {"No, you're awesome","Thank you","Blush"};
        ImageIcon icon = new ImageIcon("C:\\Users\\marsc\\OneDrive\\Dokumentumok\\Java Games\\Tests\\Button\\pistol.png");
        JOptionPane.showOptionDialog(null, "You are awesome", 
        "Secret message", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE, icon, responses, 0);

    }
}
