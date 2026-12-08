package a;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import net.proteanit.sql.DbUtils;

public class UserHome extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField loc;
    private JTable t1;
    private JScrollPane sp1;
    private JButton b1, r;

    private conn c = new conn(); // uses your DB connection class

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UserHome frame = new UserHome("guest");
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public UserHome() {
        this("guest");
    }

    public UserHome(String userSes) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(450, 190, 1500, 800);
        setResizable(true);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setForeground(Color.BLACK);
        btnLogout.setBackground(UIManager.getColor("Button.disabledForeground"));
        btnLogout.setFont(new Font("Tahoma", Font.BOLD, 10));
        btnLogout.setBounds(750, 15, 80, 30);
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(btnLogout, "Are you sure you want to logout?");
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                UserLogin obj = new UserLogin();
                obj.setTitle("Happy Learning Login");
                obj.setVisible(true);
            }
        });
        contentPane.add(btnLogout);

        JButton btnChangePassword = new JButton("Change-password");
        btnChangePassword.setBackground(UIManager.getColor("Button.disabledForeground"));
        btnChangePassword.setFont(new Font("Tahoma", Font.BOLD, 10));
        btnChangePassword.setBounds(840, 15, 135, 30);
        btnChangePassword.addActionListener(e -> {
            ChangePassword changePwd = new ChangePassword(userSes);
            changePwd.setTitle("Change Password");
            changePwd.setVisible(true);
        });
        contentPane.add(btnChangePassword);

        LocationSection();
    }

    public void LocationSection() {
        setSize(1000, 800);
        setLayout(null);

        // Background Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("a/bg.jpg"));
        Image i3 = i1.getImage().getScaledInstance(1500, 800, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(i3));
        background.setBounds(0, 0, 1500, 800);
        add(background);

        // Refresh button image
        ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("a/ref.jpg"));
        Image i7 = i5.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH);
        ImageIcon refreshIcon = new ImageIcon(i7);

        // Location Label
        JLabel lblLoc = new JLabel("ENTER THE LOCATION ");
        lblLoc.setBounds(100, 70, 550, 100);
        lblLoc.setFont(new Font("SERIF", Font.BOLD, 25));
        background.add(lblLoc);

        // Location Text Field
        loc = new JTextField();
        loc.setBounds(100, 150, 200, 60);
        background.add(loc);

        // Search Button
        b1 = new JButton("Search");
        b1.setBounds(350, 150, 100, 60);
        b1.setBackground(Color.white);
        b1.addActionListener(this);
        background.add(b1);

        // Refresh Button
        r = new JButton(refreshIcon);
        r.setBounds(850, 600, 50, 50);
        r.setBackground(Color.white);
        r.addActionListener(this);
        background.add(r);

        // Scroll Table
        sp1 = new JScrollPane();
        sp1.setBounds(100, 300, 800, 300);
        background.add(sp1);

        // Table
        t1 = new JTable();
        sp1.setViewportView(t1);

        setLocationRelativeTo(null); // Center window
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent a) {
        if (a.getSource() == b1) {
            String location = this.loc.getText().trim();
            if (location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a location to search.");
                return;
            }
            try {
                String str = "SELECT * FROM swing_demo.excel WHERE Area = '" + location + "'";
                ResultSet rs = c.s.executeQuery(str);
                t1.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error fetching data.");
            }
        } else if (a.getSource() == r) {
            try {
                String str = "SELECT * FROM swing_demo.excel";
                ResultSet rs = c.s.executeQuery(str);
                t1.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error refreshing data.");
            }
        }
    }
}
