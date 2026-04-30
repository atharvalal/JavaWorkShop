package week17.StudentCardPreviewSystem;

import javax.swing.*;

public class Launcher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Student student = new Student("12345", "John Doe", "Computer Science");
            Student student1 = new Student("12", "Rajan Mahato", "Political Science");
            
            IDCardWindow card1 = new IDCardWindow(student);
            IDCardWindow card2 = new IDCardWindow(student1);
            
            JFrame frame1 = new JFrame("Student ID Card - John Doe");
            frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame1.setSize(450, 300);
            frame1.setLocationRelativeTo(null);
            frame1.add(card1.getPanel());
            frame1.setVisible(true);
            
            JFrame frame2 = new JFrame("Student ID Card - Rajan Mahato");
            frame2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame2.setSize(450, 300);
            frame2.setLocation(500, 200);
            frame2.add(card2.getPanel());
            frame2.setVisible(true);
        });
    }
}
