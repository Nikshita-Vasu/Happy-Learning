package a;

import java.sql.*;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.InputStream;

class conn {
    public Connection c;
    public Statement s;

    public conn() {
        try {
            // Load properties from config.properties
            Properties props = new Properties();
            try (InputStream input = new FileInputStream("config.properties")) {
                props.load(input);
            }

            String url = props.getProperty("db.url");
            String username = props.getProperty("db.username");
            String password = props.getProperty("db.password");

            Class.forName("com.mysql.cj.jdbc.Driver"); // JDBC Driver
            c = DriverManager.getConnection(url, username, password);
            s = c.createStatement();

            System.out.println("✅ Connected to database successfully!");
        } catch (Exception e) {
            System.out.println("❌ Database connection failed. Please check config.properties:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new conn();
    }
}
