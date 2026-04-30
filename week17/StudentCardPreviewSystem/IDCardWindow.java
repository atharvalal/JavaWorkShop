package week17.StudentCardPreviewSystem;

import javax.swing.*;
import java.awt.*;

public class IDCardWindow {
    private JLabel studentLabel;
    
    public IDCardWindow(Student student) {
        studentLabel = new JLabel(student.getFormattedInfo(), SwingConstants.CENTER);
        studentLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        studentLabel.setForeground(Color.BLACK);
    }
    
    public JPanel getPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(studentLabel, BorderLayout.CENTER);
        return panel;
    }
}
