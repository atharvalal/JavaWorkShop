package week17;

import javax.swing.*;

public class StudentWindow extends JFrame {
    
    public StudentWindow() {
        setTitle("Student Profile");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentWindow window = new StudentWindow();
            window.setVisible(true);
        });
    }
}
