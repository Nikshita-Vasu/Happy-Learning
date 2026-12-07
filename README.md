### 📚 Happy Learning – Tuition Finder Desktop App
Happy Learning is a Java Swing-based desktop application that helps students and parents find tuition classes near their location (for classes 1 to 10). It offers information making it easier to plan schedules and manage admissions.

---

🚀 Features
🔐 User registration and login system

🧭 Search tuition classes by location

🕒 View tuition classes details

🔄 Password change functionality

🗃️ MySQL database integration using JDBC

⚙️ Credentials secured via config.properties

---

### 🛠️ Technologies Used
Java Swing (GUI)

MySQL (Database)

JDBC (Database connectivity)

NetBeans IDE

---

### 🧩 Modules
UserLogin.java – Secure login interface

UserRegistration.java – New user registration form

UserHome.java – Tuition search UI with filters

ChangePassword.java – Allows password updates

conn.java – Database connection using config.properties

---

### 📁 Setup Instructions

Clone this repository:
```
git clone https://github.com/Nikshita-Vasu/Happy-Learning.git
```
Create a MySQL database named swing_demo and import the SQLQueries.sql script.

Create a file named config.properties in the root directory:
```
db.url=jdbc:mysql://localhost:3306/swing_demo?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC

db.username=root

db.password=your_password
```
Run the project in NetBeans or your preferred Java IDE.

---

### 📷 Screenshots
![App Screenshot](HappyLeaning.png)

---

**Team**

This project was built by a team of 4:

Nikshita Vasu
Dhanshree Patil
Tanuja Yadav
Jeeya Patil

### 📄 License
This project is built for academic use. You may fork and customize it for learning purposes.
