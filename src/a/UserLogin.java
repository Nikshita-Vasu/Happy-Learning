package a;

import java.awt.*;
import java.awt.event.*;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class UserLogin extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextField textField;
    private JPasswordField passwordField;
    private JButton btnNewButton;
    private JButton b;
    private JLabel label;
    private JPanel contentPane;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UserLogin frame = new UserLogin();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public UserLogin() {
        setTitle("Happy Learning Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(260, 50, 1020, 750);
        setResizable(false);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("Login");
        lblNewLabel.setForeground(Color.BLACK);
        lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 46));
        lblNewLabel.setBounds(423, 13, 273, 93);
        contentPane.add(lblNewLabel);

        textField = new JTextField();
        textField.setFont(new Font("Tahoma", Font.PLAIN, 32));
        textField.setBounds(481, 170, 281, 68);
        contentPane.add(textField);
        textField.setColumns(10);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Tahoma", Font.PLAIN, 32));
        passwordField.setBounds(481, 286, 281, 68);
        contentPane.add(passwordField);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setForeground(Color.BLACK);
        lblUsername.setFont(new Font("Tahoma", Font.PLAIN, 31));
        lblUsername.setBounds(250, 166, 193, 52);
        contentPane.add(lblUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setForeground(Color.BLACK);
        lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 31));
        lblPassword.setBounds(250, 286, 193, 52);
        contentPane.add(lblPassword);

        b = new JButton("Create New Account");
        b.setBounds(495, 500, 270, 73);
        b.setFont(new Font("Tahoma", Font.PLAIN, 20));
        b.addActionListener(e -> {
            UserRegistration urg = new UserRegistration();
            urg.setTitle("Please Register");
            urg.setVisible(true);
            dispose();
        });
        contentPane.add(b);

        btnNewButton = new JButton("Login");
        btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 26));
        btnNewButton.setBounds(545, 392, 162, 73);
        btnNewButton.addActionListener(e -> {
            String userName = textField.getText();
            String password = new String(passwordField.getPassword());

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

                PreparedStatement st = connection.prepareStatement(
                        "SELECT name, password FROM users WHERE name=? AND password=?"
                );
                st.setString(1, userName);
                st.setString(2, password);

                ResultSet rs = st.executeQuery();
                if (rs.next()) {
                    dispose();
                    UserHome ah = new UserHome(userName);
                    ah.setTitle("Welcome");
                    ah.setVisible(true);
                    JOptionPane.showMessageDialog(btnNewButton, "You have successfully logged in");
                } else {
                    JOptionPane.showMessageDialog(btnNewButton,
                            "Wrong Username & Password.\nClick Create New Account to register.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error connecting to database. Please check config.properties.");
            }
        });
        contentPane.add(btnNewButton);

        label = new JLabel("");
        label.setBounds(0, 0, 1008, 562);
        contentPane.add(label);
    }
}
