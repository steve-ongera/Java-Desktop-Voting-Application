import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VotingApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}

// ------------------- LOGIN WINDOW -------------------
class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {
        setTitle("Voting System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        panel.add(loginButton);

        JButton exitButton = new JButton("Exit");
        panel.add(exitButton);

        add(panel);

        // Action Listeners
        loginButton.addActionListener(e -> login());
        exitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void login() {
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        // Simple hardcoded login check
        if (username.equals("admin") && password.equals("1234")) {
            dispose();
            new DashboardFrame();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}

// ------------------- DASHBOARD -------------------
class DashboardFrame extends JFrame {
    public DashboardFrame() {
        setTitle("Voter Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);

        // Sample voter data
        String[] columns = {"Voter ID", "Name", "Age", "Eligible"};
        Object[][] data = {
            {"001", "John Doe", 22, "Yes"},
            {"002", "Mary Jane", 17, "No"},
            {"003", "Paul Smith", 30, "Yes"},
            {"004", "Lucy Wangui", 19, "Yes"}
        };

        JTable table = new JTable(data, columns);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }
}
