import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

    public class StudentApp extends JFrame {

        JLabel idLabel;
        JLabel nameLabel;
        JLabel ageLabel;
        JLabel phoneLabel;
        JLabel courseLabel;
        JLabel genderLabel;
        JLabel skillLabel;

        JTextField idField;
        JTextField nameField;
        JTextField ageField;
        JTextField phoneField;

        JComboBox<String> courseComboBox;

        JRadioButton maleRadioButton;
        JRadioButton femaleRadioButton;
        JRadioButton otherRadioButton;
        ButtonGroup genderGroup;

        JCheckBox javaCheckBox;
        JCheckBox pythonCheckBox;
        JCheckBox webCheckBox;


        JButton addButton;
        JButton resetButton;
        JButton searchButton;
        JButton deleteButton;


        JTable studentTable;
        JScrollPane tableScrollPane;
        DefaultTableModel tableModel;

        public StudentApp() {
            setTitle("Student Registration System");
            setSize(1080, 1920);
            setLayout(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


            idLabel = new JLabel("Student ID:");
            idLabel.setBounds(30, 20, 100, 25);
            add(idLabel);

            nameLabel = new JLabel("Student Name:");
            nameLabel.setBounds(30, 60, 100, 25);
            add(nameLabel);

            ageLabel = new JLabel("Age:");
            ageLabel.setBounds(30, 100, 100, 25);
            add(ageLabel);

            phoneLabel = new JLabel("Phone:");
            phoneLabel.setBounds(30, 140, 100, 25);
            add(phoneLabel);

            courseLabel = new JLabel("Course:");
            courseLabel.setBounds(30, 180, 100, 25);
            add(courseLabel);

            genderLabel = new JLabel("Gender:");
            genderLabel.setBounds(30, 220, 100, 25);
            add(genderLabel);

            skillLabel = new JLabel("Skills:");
            skillLabel.setBounds(30, 260, 100, 25);
            add(skillLabel);


            idField = new JTextField();
            idField.setBounds(140, 20, 180, 25);
            add(idField);

            nameField = new JTextField();
            nameField.setBounds(140, 60, 180, 25);
            add(nameField);

            ageField = new JTextField();
            ageField.setBounds(140, 100, 180, 25);
            add(ageField);

            phoneField = new JTextField();
            phoneField.setBounds(140, 140, 180, 25);
            add(phoneField);


            String[] courses = {"BSc", "BBA", "BIT", "BCA", "BIM", "BHM", "CSIT", "BBS", "Other"};
            courseComboBox = new JComboBox<String>(courses);
            courseComboBox.setBounds(140, 180, 180, 25);
            add(courseComboBox);


            maleRadioButton = new JRadioButton("Male");
            femaleRadioButton = new JRadioButton("Female");
            otherRadioButton = new JRadioButton("Other");

            maleRadioButton.setBounds(140, 220, 70, 25);
            femaleRadioButton.setBounds(210, 220, 80, 25);
            otherRadioButton.setBounds(290, 220, 70, 25);

            genderGroup = new ButtonGroup();
            genderGroup.add(maleRadioButton);
            genderGroup.add(femaleRadioButton);
            genderGroup.add(otherRadioButton);

            add(maleRadioButton);
            add(femaleRadioButton);
            add(otherRadioButton);


            javaCheckBox = new JCheckBox("Java");
            pythonCheckBox = new JCheckBox("Python");
            webCheckBox = new JCheckBox("Web");

            javaCheckBox.setBounds(140, 260, 70, 25);
            pythonCheckBox.setBounds(210, 260, 80, 25);
            webCheckBox.setBounds(290, 260, 70, 25);

            add(javaCheckBox);
            add(pythonCheckBox);
            add(webCheckBox);


            addButton = new JButton("Submit / Add");
            addButton.setBounds(30, 320, 120, 30);
            add(addButton);

            resetButton = new JButton("Reset");
            resetButton.setBounds(160, 320, 100, 30);
            add(resetButton);

            searchButton = new JButton("Search");
            searchButton.setBounds(270, 320, 100, 30);
            add(searchButton);

            deleteButton = new JButton("Delete");
            deleteButton.setBounds(380, 320, 100, 30);
            add(deleteButton);


            String[] columnNames = {"ID", "Name", "Course", "Gender", "Skills"};

            Object[][] rowData = {};

            tableModel = new DefaultTableModel(rowData, columnNames) {
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            studentTable = new JTable(tableModel);
            studentTable.setRowHeight(25);
            studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);


            tableScrollPane = new JScrollPane(studentTable);
            tableScrollPane.setBounds(30, 380, 760, 150);
            add(tableScrollPane);

            setVisible(true);
        }


        public void checkFormState() {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String age = ageField.getText().trim();
            String phone = phoneField.getText().trim();

            if (!id.isEmpty() && !name.isEmpty() && !age.isEmpty() && !phone.isEmpty()) {
                addButton.setEnabled(true);
            } else {
                addButton.setEnabled(false);
            }
        }


        public boolean validateForm() {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String ageText = ageField.getText().trim();
            String phone = phoneField.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Student ID cannot be empty");
                return false;
            }

            try {
                Integer.parseInt(id);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Student ID must be a number");
                return false;
            }

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name cannot be empty");
                return false;
            }

            int age;
            try {
                age = Integer.parseInt(ageText);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Age must be a number");
                return false;
            }

            if (age < 16 || age > 100) {
                JOptionPane.showMessageDialog(this, "Age must be between 16 and 100");
                return false;
            }

            if (!phone.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "Phone must be 10 digits");
                return false;
            }

            return true;
        }


        public void showSelectedRow() {
            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a row first");
            } else {
                Object id = studentTable.getValueAt(selectedRow, 0);
                JOptionPane.showMessageDialog(this, "Selected Student ID: " + id);
            }
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    new StudentApp();
                }
            });
        }

    }

