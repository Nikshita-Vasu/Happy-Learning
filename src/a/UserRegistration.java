package a;

import java.awt.*;
import java.awt.event.*;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class UserRegistration extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField firstname, lastname, email, username, mob;
    private JPasswordField passwordField;
    private JButton btnRegister;

    public UserRegistration() {
        setTitle("User Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(450, 190, 1014, 597);
        setResizable(false);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("New User Register");
        lblTitle.setFont(new Font("Times New Roman", Font.PLAIN, 42));
        lblTitle.setBounds(362, 52, 325, 50);
        contentPane.add(lblTitle);

        // Labels and TextFields
        String[] labels = {"First name", "Last name", "Email address", "Username", "Password", "Mobile number"};
        int[][] positions = {{58,152}, {58,243}, {58,324}, {542,159}, {542,245}, {542,329}};

        for (int i = 0; i < labels.length; i++) {
            JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("Tahoma", Font.PLAIN, 20));
            label.setBounds(positions[i][0], positions[i][1], 150, 30);
            contentPane.add(label);
        }

        firstname = new JTextField();
        firstname.setFont(new Font("Tahoma", Font.PLAIN, 32));
        firstname.setBounds(214, 151, 228, 50);
        contentPane.add(firstname);

        lastname = new JTextField();
        lastname.setFont(new Font("Tahoma", Font.PLAIN, 32));
        lastname.setBounds(214, 235, 228, 50);
        contentPane.add(lastname);

        email = new JTextField();
        email.setFont(new Font("Tahoma", Font.PLAIN, 32));
        email.setBounds(214, 320, 228, 50);
        contentPane.add(email);

        username = new JTextField();
        username.setFont(new Font("Tahoma", Font.PLAIN, 32));
        username.setBounds(707, 151, 228, 50);
        contentPane.add(username);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Tahoma", Font.PLAIN, 32));
        passwordField.setBounds(707, 235, 228, 50);
        contentPane.add(passwordField);

        mob = new JTextField();
        mob.setFont(new Font("Tahoma", Font.PLAIN, 32));
        mob.setBounds(707, 320, 228, 50);
        contentPane.add(mob);

        btnRegister = new JButton("Register");
        btnRegister.setFont(new Font("Tahoma", Font.PLAIN, 22));
        btnRegister.setBounds(399, 447, 259, 74);
        btnRegister.addActionListener(e -> handleRegistration());
        contentPane.add(btnRegister);
    }

    private void handleRegistration() {
        String firstName = firstname.getText();
        String lastName = lastname.getText();
        String emailId = email.getText();
        String uname = username.getText();
        String mobileNumber = mob.getText();
        String password = new String(passwordField.getPassword());

        if (mobileNumber.length() != 10 || !mobileNumber.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "❌ Enter a valid 10-digit mobile number");
            return;
        }

        try {
            // Load DB credentials from config.properties
            Properties props = new Properties();
            try (InputStream input = new FileInputStream("config.properties")) {
                props.load(input);
            }

            String dbUrl = props.getProperty("db.url");
            String dbUser = props.getProperty("db.username");
            String dbPass = props.getProperty("db.password");

            Connection connection = DriverManager.getConnection(dbUrl, dbUser, dbPass);

            String query = "INSERT INTO users (name, password, firstName, lastName, emailId, mobileNumber) " +
                           "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = connection.prepareStatement(query);
            pst.setString(1, uname);
            pst.setString(2, password);
            pst.setString(3, firstName);
            pst.setString(4, lastName);
            pst.setString(5, emailId);
            pst.setString(6, mobileNumber);

            int x = pst.executeUpdate();
            if (x > 0) {
                JOptionPane.showMessageDialog(this, "✅ Account created for " + firstName);
                dispose();
                UserLogin login = new UserLogin();
                login.setTitle("Happy Learning Login");
                login.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Registration failed. Try again.");
            }

            connection.close();
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate")) {
                JOptionPane.showMessageDialog(this, "⚠️ Username already exists. Try a different one.");
            } else {
                e.printStackTrace();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Failed to read config.properties");
            e.printStackTrace();
        }
    }
}
