package week22;

import javax.swing.*;
import javax.xml.namespace.QName;
import java.awt.*;
import java.awt.event.*;

public class  NameFieldException extends JFrame  {
    private JPanel panel;
    private JLabel nameLabel;
    private JTextField nameField;

    public  NameFieldException(){
        setTitle("Name Field Exception");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300, 100);
        setLocationRelativeTo(null);
        panel = new JPanel();
        panel.setLayout(new FlowLayout());
        nameLabel = new JLabel("Enter your name:");
        nameField = new JTextField();
        panel.add(nameLabel);
        panel.add(nameField);
        add(BorderLayout.NORTH,panel);
        setVisible(true);



    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(()-> new NameFieldException() {

        });
    }
}



