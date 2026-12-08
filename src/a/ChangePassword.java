package a;

import java.awt.*;
import java.awt.event.*;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ChangePassword extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;
    private JLabel lblEnterNewPassword;

    public ChangePassword(String name) {
        setTitle("Change Password");
        setBounds(450, 360, 1024, 234);
        setResizable(false);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        textField = new JTextField();
        textField.setFont(new Font("Tahoma", Font.PLAIN, 34));
        textField.setBounds(373, 35, 609, 67);
        contentPane.add(textField);
        textField.setColumns(10);

        JButton btnSubmit = new JButton("Enter");
        btnSubmit.setFont(new Font("Tahoma", Font.PLAIN, 29));
        btnSubmit.setBackground(new Color(240, 240, 240));
        btnSubmit.setBounds(438, 127, 170, 59);
        contentPane.add(btnSubmit);

        lblEnterNewPassword = new JLabel("Enter New Password:");
        lblEnterNewPassword.setFont(new Font("Tahoma", Font.PLAIN, 30));
        lblEnterNewPassword.setBounds(45, 37, 326, 67);
        contentPane.add(lblEnterNewPassword);

        // Action listener
        btnSubmit.addActionListener(e -> handlePasswordChange(name));
    }

    private void handlePasswordChange(String name) {
        String newPassword = textField.getText();

        try {
            // Load database properties
            Properties props = new Properties();
            try (InputStream input = new FileInputStream("config.properties")) {
                props.load(input);
            }

            String url = props.getProperty("db.url");
            String username = props.getProperty("db.username");
            String password = props.getProperty("db.password");

            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement st = con.prepareStatement("UPDATE users SET password = ? WHERE name = ?");
            st.setString(1, newPassword);
            st.setString(2, name);

            int result = st.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "✅ Password successfully changed.");
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ User not found.");
            }

            con.close();
        } catch (SQLException sqlEx) {
            sqlEx.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Database error: " + sqlEx.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}
