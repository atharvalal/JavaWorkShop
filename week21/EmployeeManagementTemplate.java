package week21;
import java.awt.event.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class EmployeeManagementTemplate extends JFrame implements ActionListener {

    // UI Components
    private JLabel headerLabel;
    private JTextField empIdField, nameField, salaryField;
    private JRadioButton fullTime, partTime, contract;
    private JCheckBox healthInsurance, dentalInsurance, retirementPlan;
    private JComboBox<String> departmentBox;
    private JTextArea displayArea;
    private JLabel charCountLabel, mousePositionLabel;
    private JLabel statusLabel;

    // Employee list
    private ArrayList<Employee> employeeList = new ArrayList<>();


    public EmployeeManagementTemplate() {
        setTitle("Employee Management System");
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);

        // ===== Header =====
        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER));
        headerLabel = new JLabel("<html><h1>Employee Management System</h1></html>");
        header.add(headerLabel);
        header.setBackground(new Color(70, 130, 200));
        headerLabel.setForeground(Color.WHITE);
        add(header, BorderLayout.NORTH);
        headerLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                headerLabel.setText("<html><h1>Employee Records View</h1></html>");
                headerLabel.setBackground(Color.ORANGE);
                header.setBackground(Color.ORANGE);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                headerLabel.setText("<html><h1>Employee Management System</h1></html>");
                header.setBackground(new Color(70, 130, 200));
                headerLabel.setForeground(Color.WHITE);
            }
        });

        // TODO 1: Add MouseListener to header for hover effects
        // When mouse enters: change header text to "Employee Records View" and background color to an orange color
        // When mouse exits: revert to original text and color


        // ===== Sidebar =====
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBackground(new Color(240, 240, 240));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton addBtn = new JButton("Add Employee");
        addBtn.addActionListener(this);
        JButton viewBtn = new JButton("View Employees");
        viewBtn.addActionListener(this);
        JButton updateBtn = new JButton("Update Employee");
        updateBtn.addActionListener(this);
        JButton deleteBtn = new JButton("Delete Employee");
        deleteBtn.addActionListener(this);
        JButton searchBtn = new JButton("Search Employee");
        searchBtn.addActionListener(this);

        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(addBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(viewBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(updateBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(deleteBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(searchBtn);
        sidebar.add(Box.createVerticalGlue());

        add(sidebar, BorderLayout.WEST);

        // ===== Form Panel =====
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        form.setBackground(Color.WHITE);


        // TODO 2: Add MouseMotionListener to form panel
        // When mouse moves, update mousePositionLabel with coordinates
        form.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseMoved(MouseEvent e) {
                mousePositionLabel.setText("<html><h3>Mouse Position: (" + e.getX() + ", " + e.getY() + ")</h3></html>");
            }
        });


        // Name Field
        nameField = new JTextField(20);
        JPanel namePanel = createFieldPanel("Full Name:", nameField);
        form.add(namePanel);
        form.add(Box.createRigidArea(new Dimension(0, 10)));
        // TODO 3: Add FocusListener to name field
        // When focused gained, if text is "Enter full name", clear it and set text color to black
        // When focus lost, if text is empty, set it to "Enter full name" and text color to gray
        nameField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (nameField.getText().equals("Enter full name")) {
                    nameField.setText("");
                    nameField.setForeground(Color.BLACK);
                    nameField.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));
                }
            }
            public void focusLost(FocusEvent e) {
                if (nameField.getText().isEmpty()) {
                    nameField.setText("Enter full name");
                    nameField.setForeground(Color.GRAY);

                }
            }
        });
        nameField.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                charCountLabel.setText("<html><h3>Characters: " + (nameField.getText().length() + 1) + "</h3></html>");
            }
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE && nameField.getText().length() > 0) {
                    charCountLabel.setText("<html><h3>Characters: " + (nameField.getText().length() - 1) + "</h3></html>");
                }
            }
        });

        // Salary Field
        salaryField = new JTextField(20);
        JPanel salaryPanel = createFieldPanel("Salary", salaryField);
        form.add(salaryPanel);
        form.add(Box.createRigidArea(new Dimension(0, 10)));
        salaryField.addKeyListener(new KeyAdapter() {
            public  void keyTyped(KeyEvent e) {
                char keychar = e.getKeyChar();
                if (!Character.isDigit(keychar)) {
                    e.consume();
                }
                charCountLabel.setText("<html><h3>Characters: " + (salaryField.getText().length() + 1)+ "</h3></html>");
            }



        });
        // Employment Type
        JPanel employmentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        employmentPanel.add(new JLabel("Employment Type:"));
        fullTime = new JRadioButton("Full-Time");
        partTime = new JRadioButton("Part-Time");
        contract = new JRadioButton("Contract");
        ButtonGroup empGroup = new ButtonGroup();
        empGroup.add(fullTime);
        empGroup.add(partTime);
        empGroup.add(contract);
        employmentPanel.add(fullTime);
        employmentPanel.add(partTime);
        employmentPanel.add(contract);
        form.add(employmentPanel);
        form.add(Box.createRigidArea(new Dimension(0, 10)));

        // Benefits
        JPanel benefitsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        benefitsPanel.add(new JLabel("Benefits:"));
        healthInsurance = new JCheckBox("Health Insurance");
        dentalInsurance = new JCheckBox("Dental Insurance");
        retirementPlan = new JCheckBox("Retirement Plan");
        benefitsPanel.add(healthInsurance);
        benefitsPanel.add(dentalInsurance);
        benefitsPanel.add(retirementPlan);
        form.add(benefitsPanel);
        form.add(Box.createRigidArea(new Dimension(0, 10)));

        // Department
        JPanel deptPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        deptPanel.add(new JLabel("Department:"));
        String[] departments = {"IT", "HR", "Finance", "Marketing", "Operations"};
        departmentBox = new JComboBox<>(departments);
        deptPanel.add(departmentBox);
        form.add(deptPanel);
        form.add(Box.createRigidArea(new Dimension(0, 10)));

        // Action Buttons
        JButton registerBtn = new JButton("Register Employee");
        registerBtn.addActionListener(this);
        JButton clearFormBtn = new JButton("Clear Form");
        clearFormBtn.addActionListener(this);
        JButton clearAllBtn = new JButton("Clear All Records");
        clearAllBtn.addActionListener(this);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnPanel.add(registerBtn);
        btnPanel.add(clearFormBtn);
        btnPanel.add(clearAllBtn);
        form.add(btnPanel);

        add(form, BorderLayout.CENTER);

        // ===== Display Area =====
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setPreferredSize(new Dimension(400, 0));

        displayArea = new JTextArea(20, 30);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        displayArea.setBackground(new Color(252, 252, 252));
        rightPanel.add(new JScrollPane(displayArea), BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);

        // ===== Footer =====
        JPanel footer = new JPanel(new GridLayout(1, 2));
        footer.setBackground(new Color(60, 60, 60));
        footer.setPreferredSize(new Dimension(0, 60));

        charCountLabel = new JLabel("<html><h3>Characters: 0</h3></html>");
        mousePositionLabel = new JLabel("<html><h3>Mouse Position: (0, 0)</h3></html>");
        statusLabel = new JLabel("<html><h3>Status: Ready</h3></html>");

        charCountLabel.setForeground(Color.WHITE);
        mousePositionLabel.setForeground(Color.WHITE);
        statusLabel.setForeground(Color.WHITE);

        JPanel leftFooter = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftFooter.setBackground(new Color(60, 60, 60));
        leftFooter.add(charCountLabel);
        leftFooter.add(mousePositionLabel);

        JPanel rightFooter = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightFooter.setBackground(new Color(60, 60, 60));
        rightFooter.add(statusLabel);

        footer.add(leftFooter);
        footer.add(rightFooter);
        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        switch (cmd) {
            case "Register Employee":
                registerEmployee();
                break;
            case "Clear Form":
                clearForm();
                break;
            case "Clear All Records":
                clearAllRecords();
                break;
        }
    }
    private void validateName() {
            String name = nameField.getText().trim();

            if (name.isEmpty() || name.isBlank()) {
                throw new IllegalArgumentException("Name field cannot be empty or contain only spaces.");
            }
            if (name.equals("Enter full name")) {
                throw new IllegalArgumentException("Please enter a valid full name.");
            }
            if (!name.matches("[a-zA-Z ]+")) {
                throw new IllegalArgumentException("Name must contain letters only.");
            }
    }

    private void validateSalary() {
        String salary = salaryField.getText().trim();

        if (salary.isEmpty()) {
            throw new IllegalArgumentException("Salary field cannot be empty.");
        }
        if (salary.matches(".*[a-zA-Z].*")) {
            throw new IllegalArgumentException("Salary must not contain letters.");
        }
        if (salary.matches(".*[^0-9.].*")) {
            throw new IllegalArgumentException("Invalid Salary Input.");
        }

        double salaryValue = Double.parseDouble(salary);
        if (salaryValue < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
    }
    private boolean validateForm() {
        // Name validation
        try {
            validateName();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Name Error",
                    JOptionPane.ERROR_MESSAGE);
            nameField.requestFocus();
            return false;
        }

        // Salary validation
        try {
            validateSalary();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Salary Error",
                    JOptionPane.ERROR_MESSAGE);
            salaryField.requestFocus();
            return false;
        }

        // Employment type validation
        try {
            if (!fullTime.isSelected() && !partTime.isSelected() && !contract.isSelected()) {
                throw new IllegalArgumentException("Please select an employment type.");
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Employment Type Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }


    // ===== Register Employee =====
    private void registerEmployee() {

        if (!validateForm()) {
            return;
        }

        // Safe to save
        try {
            String name = nameField.getText().trim();
            double salary = Double.parseDouble(salaryField.getText().trim());

            String type;
            if (fullTime.isSelected()) type = "Full-Time";
            else if (partTime.isSelected()) type = "Part-Time";
            else type = "Contract";

            String department = (String) departmentBox.getSelectedItem();

            ArrayList<String> benefits = new ArrayList<>();
            if (healthInsurance.isSelected()) benefits.add("Health Insurance");
            if (dentalInsurance.isSelected()) benefits.add("Dental Insurance");
            if (retirementPlan.isSelected()) benefits.add("Retirement Plan");

            Employee emp = new Employee(name, salary, type, benefits, department);
            employeeList.add(emp);

            displayArea.setText("");
            for (Employee e : employeeList) {
                displayArea.append(e.toString() + "\n\n");
            }

            JOptionPane.showMessageDialog(this,
                    "Employee Saved Successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            statusLabel.setText("<html><h3>Status: Employee registered!</h3></html>");
            clearForm();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Invalid Salary Input. Please enter a valid number.",
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
            salaryField.requestFocus();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Unexpected error while saving: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    private void clearFormValidation(){
        // Reset text fields with placeholders
        if (nameField != null) {
            nameField.setText("Enter full name");
            nameField.setForeground(Color.GRAY);
        }
        if (salaryField != null) {
            salaryField.setText("");
        }

        // Reset radio buttons
        if (fullTime != null) fullTime.setSelected(false);
        if (partTime != null) partTime.setSelected(false);
        if (contract != null) contract.setSelected(false);

        // Reset checkboxes
        if (healthInsurance != null) healthInsurance.setSelected(false);
        if (dentalInsurance != null) dentalInsurance.setSelected(false);
        if (retirementPlan != null) retirementPlan.setSelected(false);

        // Reset dropdown
        if (departmentBox != null) departmentBox.setSelectedIndex(0);

        // Reset char count label
        if (charCountLabel != null) {
            charCountLabel.setText("<html><h3>Characters: 0</h3></html>");
        }

        // Update status
        if (statusLabel != null) {
            statusLabel.setText("<html><h3>Status: Form cleared</h3></html>");
        }

    }
    // ===== Clear Form =====
    private void clearForm() {
        try {
            clearFormValidation();
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(this,
                    "Some form components could not be reset: " + e.getMessage(),
                    "Reset Error",
                    JOptionPane.WARNING_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "An unexpected error occurred while clearing the form: " + e.getMessage(),
                    "Reset Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== Clear All Records =====
    private void clearAllRecords() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to clear all employee records?",
                "Confirm Clear All",
                JOptionPane.YES_NO_OPTION

        );
        if (confirm == JOptionPane.YES_OPTION) {
            employeeList.clear();
            displayArea.setText("");
            statusLabel.setText("<html><h3>Status: All records cleared</h3></html>");
        }
    }

    private JPanel createFieldPanel(String label, JTextField field) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel jlabel = new JLabel(label);
        jlabel.setPreferredSize(new Dimension(120, 25));
        panel.add(jlabel);
        field.setPreferredSize(new Dimension(300, 30));
        panel.add(field);
        panel.setBackground(Color.WHITE);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmployeeManagementTemplate());
    }
}