import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Color;
public class Hangman {
    public static void main (String [] args){
        JFrame frame =new JFrame();
        frame.setTitle("Hangman Game");
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(Color.GRAY);

        JLabel titleLabel = new JLabel ("HANGMAN GAME");
        titleLabel.setText("HANGMAN GAME");
        titleLabel.setForeground(Color.RED);
        panel.add(titleLabel);
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);


    }

    
}
