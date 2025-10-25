import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EmployeeApp extends JFrame {
    Connection con;

    // CardLayout and Panels
    CardLayout cardLayout;
    JPanel mainPanel;

    // Signup Components
    JTextField txtSignUsername, txtSignEmail;
    JPasswordField txtSignPassword;
    JButton btnSignupNext;

    // Login Components
    JTextField txtLoginEmail;
    JPasswordField txtLoginPassword;
    JButton btnLogin, btnGoSignup;

    // --- Dashboard Components (CRUD) ---
    JPanel dashboardPanel;
    JTextField txtId, txtName, txtAge, txtDepartment;
    JButton btnAdd, btnUpdate, btnDelete, btnClear;
    JTable table;
    DefaultTableModel model;

    public EmployeeApp() {
        setTitle("Employee Management App");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        connectDB();

        // --- CardLayout ---
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createSignupPanel(), "signup");
        mainPanel.add(createLoginPanel(), "login");
        mainPanel.add(createDashboardPanel(), "dashboard");

        add(mainPanel);
        cardLayout.show(mainPanel, "signup"); // start with Signup

        setVisible(true);
    }

    // --- Database Connection ---
    void connectDB() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=EmployeeDB;encrypt=false";
            con = DriverManager.getConnection(url, "sa", "123456");

            // Ensure Employee table exists
            Statement st = con.createStatement();
            st.execute("IF OBJECT_ID('Employees', 'U') IS NULL " +
                    "CREATE TABLE Employees(" +
                    "id INT PRIMARY KEY IDENTITY(1,1), " +
                    "name VARCHAR(100), age INT, department VARCHAR(100))");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- Signup Page ---
    JPanel createSignupPanel() {
        JPanel panel = new JPanel(null);

        JLabel lblTitle = new JLabel("Signup", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBounds(0, 20, 800, 30);
        panel.add(lblTitle);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(200, 80, 100, 25);
        panel.add(lblUser);
        txtSignUsername = new JTextField();
        txtSignUsername.setBounds(320, 80, 200, 25);
        panel.add(txtSignUsername);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(200, 130, 100, 25);
        panel.add(lblEmail);
        txtSignEmail = new JTextField();
        txtSignEmail.setBounds(320, 130, 200, 25);
        panel.add(txtSignEmail);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(200, 180, 100, 25);
        panel.add(lblPass);
        txtSignPassword = new JPasswordField();
        txtSignPassword.setBounds(320, 180, 200, 25);
        panel.add(txtSignPassword);

        btnSignupNext = new JButton("Sign Up");
        btnSignupNext.setBounds(320, 230, 100, 30);
        panel.add(btnSignupNext);

        JButton btnGoLogin = new JButton("Go to Login");
        btnGoLogin.setBounds(430, 230, 120, 30);
        panel.add(btnGoLogin);

        // Actions
        btnSignupNext.addActionListener(e -> registerUser());
        btnGoLogin.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        return panel;
    }

    // --- Login Page ---
    JPanel createLoginPanel() {
        JPanel panel = new JPanel(null);

        JLabel lblTitle = new JLabel("Login", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBounds(0, 20, 800, 30);
        panel.add(lblTitle);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(200, 100, 100, 25);
        panel.add(lblEmail);
        txtLoginEmail = new JTextField();
        txtLoginEmail.setBounds(320, 100, 200, 25);
        panel.add(txtLoginEmail);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(200, 150, 100, 25);
        panel.add(lblPass);
        txtLoginPassword = new JPasswordField();
        txtLoginPassword.setBounds(320, 150, 200, 25);
        panel.add(txtLoginPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(320, 200, 100, 30);
        panel.add(btnLogin);

        btnGoSignup = new JButton("Sign Up");
        btnGoSignup.setBounds(430, 200, 100, 30);
        panel.add(btnGoSignup);

        // Actions
        btnLogin.addActionListener(e -> loginUser());
        btnGoSignup.addActionListener(e -> cardLayout.show(mainPanel, "signup"));

        return panel;
    }

    // --- Dashboard Page (Employee CRUD) ---
    JPanel createDashboardPanel() {
        dashboardPanel = new JPanel(null);

        JLabel lblTitle = new JLabel("Employee Dashboard", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBounds(0, 10, 800, 30);
        dashboardPanel.add(lblTitle);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20, 60, 50, 25);
        dashboardPanel.add(lblId);
        txtId = new JTextField();
        txtId.setBounds(80, 60, 100, 25);
        txtId.setEditable(true);
        dashboardPanel.add(txtId);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(200, 60, 50, 25);
        dashboardPanel.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(260, 60, 150, 25);
        dashboardPanel.add(txtName);

        JLabel lblAge = new JLabel("Age:");
        lblAge.setBounds(430, 60, 50, 25);
        dashboardPanel.add(lblAge);
        txtAge = new JTextField();
        txtAge.setBounds(480, 60, 50, 25);
        dashboardPanel.add(txtAge);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setBounds(550, 60, 80, 25);
        dashboardPanel.add(lblDept);
        txtDepartment = new JTextField();
        txtDepartment.setBounds(640, 60, 120, 25);
        dashboardPanel.add(txtDepartment);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(80, 100, 80, 30);
        dashboardPanel.add(btnAdd);
        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(180, 100, 80, 30);
        dashboardPanel.add(btnUpdate);
        btnDelete = new JButton("Delete");
        btnDelete.setBounds(280, 100, 80, 30);
        dashboardPanel.add(btnDelete);
        btnClear = new JButton("Clear");
        btnClear.setBounds(380, 100, 80, 30);
        dashboardPanel.add(btnClear);

        model = new DefaultTableModel();
        table = new JTable(model);
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Department");

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 150, 700, 350);
        dashboardPanel.add(scroll);

        // Actions
        btnAdd.addActionListener(e -> addEmployee());
        btnUpdate.addActionListener(e -> updateEmployee());
        btnDelete.addActionListener(e -> deleteEmployee());
        btnClear.addActionListener(e -> clearFields());
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtId.setText(model.getValueAt(row, 0).toString());
                    txtName.setText(model.getValueAt(row, 1).toString());
                    txtAge.setText(model.getValueAt(row, 2).toString());
                    txtDepartment.setText(model.getValueAt(row, 3).toString());
                }
            }
        });

        loadEmployees();

        return dashboardPanel;
    }

    // --- Signup Logic ---
    void registerUser() {
        try {
            String user = txtSignUsername.getText();
            String email = txtSignEmail.getText();
            String pass = new String(txtSignPassword.getPassword());

            if (user.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO Users(username, email, password) VALUES (?, ?, ?)");
            pst.setString(1, user);
            pst.setString(2, email);
            pst.setString(3, pass);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Signup successful! Please login.");
            cardLayout.show(mainPanel, "login");

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Email already exists!");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // --- Login Logic ---
    void loginUser() {
        try {
            String email = txtLoginEmail.getText();
            String pass = new String(txtLoginPassword.getPassword());

            PreparedStatement pst = con.prepareStatement(
                    "SELECT * FROM Users WHERE email=? AND password=?");
            pst.setString(1, email);
            pst.setString(2, pass);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                loadEmployees(); // load employees when dashboard opens
                cardLayout.show(mainPanel, "dashboard");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Email or Password!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // --- CRUD Methods ---
    void loadEmployees() {
        try {
            model.setRowCount(0);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Employees");
            while (rs.next()) {
                model.addRow(new Object[] {
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("department")
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void addEmployee() {
        try {
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String dept = txtDepartment.getText();

            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO Employees(name, age, department) VALUES(?,?,?)");
            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, dept);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Employee Added!");
            loadEmployees();
            clearFields();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void updateEmployee() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String dept = txtDepartment.getText();

            PreparedStatement pst = con.prepareStatement(
                    "UPDATE Employees SET name=?, age=?, department=? WHERE id=?");
            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, dept);
            pst.setInt(4, id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Employee Updated!");
            loadEmployees();
            clearFields();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void deleteEmployee() {
        try {
            int id = Integer.parseInt(txtId.getText());
            PreparedStatement pst = con.prepareStatement("DELETE FROM Employees WHERE id=?");
            pst.setInt(1, id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Employee Deleted!");
            loadEmployees();
            clearFields();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtAge.setText("");
        txtDepartment.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EmployeeApp::new);
    }
}
