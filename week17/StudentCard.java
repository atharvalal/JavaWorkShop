package week17;
import javax.swing.*;
import java.awt.*;

public class StudentCard extends JFrame {
    private JPanel panel;
    private JLabel label;


    public StudentCard(){
        setTitle("Student Card");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500,500);
        setLocationRelativeTo(null);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.darkGray);

        label = new JLabel("<html><body style='text-align:center;'><h2>Student Card</h2><p>Name: Shishir Mishra</p><p>Module: Programming</p><p>College: Islington College</p></body></html>",SwingConstants.CENTER);
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label.setBounds(50, 50, 400, 150);
        label.setForeground(Color.white);
        panel.add(label);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentCard studentCard = new StudentCard();
            studentCard.setVisible(true);
        });
    }
}
