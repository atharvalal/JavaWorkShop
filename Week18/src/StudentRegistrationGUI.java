import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentRegistrationGUI extends JFrame {
    JTextField txtId, txtName;
    JComboBox<String> cmbCourse;
    JRadioButton rbMale, rbFemale;
    JButton btnAdd, btnReset;
    JTable table;
    DefaultTableModel model;

    public StudentRegistrationGUI() {
        setTitle("Student Registration");
        setSize(500, 400);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.add(new JLabel("ID:"));
        txtId = new JTextField(10);
        inputPanel.add(txtId);
        
        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField(10);
        inputPanel.add(txtName);
        
        inputPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();
        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);
        inputPanel.add(genderPanel);
        
        inputPanel.add(new JLabel("Course:"));
        String[] courses = {"BSc", "BBA", "BIT", "MBS"};
        cmbCourse = new JComboBox<>(courses);
        inputPanel.add(cmbCourse);
        
        add(inputPanel);
        
        // Buttons
        JPanel buttonPanel = new JPanel();
        btnAdd = new JButton("Add");
        btnReset = new JButton("Reset");
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnReset);
        add(buttonPanel);
        
        // Table
        String[] columns = {"ID", "Name", "Gender", "Course"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        add(new JScrollPane(table));
        
        // Actions
        btnAdd.addActionListener(e -> addStudent());
        btnReset.addActionListener(e -> resetForm());
    }

    private void addStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText().trim();
            
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name required!");
                return;
            }
            
            String gender = rbMale.isSelected() ? "Male" : "Female";
            String course = cmbCourse.getSelectedItem().toString();
            
            Student s = new Student(id, name, gender, course);
            if (Student.addStudent(s)) {
                model.addRow(new Object[]{id, name, gender, course});
                resetForm();
                JOptionPane.showMessageDialog(this, "Student added!");
            } else {
                JOptionPane.showMessageDialog(this, "Duplicate ID!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID must be numeric!");
        }
    }
    
    private void resetForm() {
        txtId.setText("");
        txtName.setText("");
        rbMale.setSelected(false);
        rbFemale.setSelected(false);
        cmbCourse.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        new StudentRegistrationGUI().setVisible(true);
    }
}