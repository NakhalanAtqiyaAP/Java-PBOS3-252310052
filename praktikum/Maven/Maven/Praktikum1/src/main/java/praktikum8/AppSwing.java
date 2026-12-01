package praktikum8;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.WindowConstants;
import javax.swing.JLabel;
import java.awt.FlowLayout;

public class AppSwing extends JFrame {
    AppSwing() {
        setSize(300, 300);
        setResizable(false);
        setTitle("Test PBO");

        setLocationRelativeTo(null);

        // JLabel labelNama = new JLabel();

        GenerateUI(this);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new AppSwing();
    }

    private void GenerateUI(JFrame frame){
        JButton button1 = new JButton("Button 1");
        JButton button2 = new JButton("Button 2");
        JButton button3 = new JButton("Button 3");
        JButton button4 = new JButton("Button 4");

        // frame.setLayout(new FlowLayout());
         frame.setLayout(new FlowLayout(FlowLayout.RIGHT));

        frame.add(button1);
        frame.add(button2);
        frame.add(button3);
        frame.add(button4);
        
    }
}