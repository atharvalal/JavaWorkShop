package week17;
import javax.swing.*;
import java.awt.*;

public class LibraryNotice {
    private JPanel panel;
    private JLabel label;


    public  LibraryNotice() {
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.darkGray);

        label = new JLabel("Library opens at 7:00 AM");
        label.setForeground(Color.white);
        label.setBounds(100, 100, 200, 30);
        panel.add(label);



    }

    public JPanel getPanel(){
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Library Notice");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 500);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            LibraryNotice libraryNotice = new LibraryNotice();
            frame.add(libraryNotice.getPanel());
            frame.setVisible(true);
        });
    }


}
