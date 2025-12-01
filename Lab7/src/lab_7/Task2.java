package lab_7;
import javax.swing.*;
import java.awt.*;
public class Task2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Swing Login");
        frame.setSize(350, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel Welcome = new JLabel("Welcome");
        Welcome.setFont(new Font("Arial", Font.BOLD, 22));
        Welcome.setBounds(120, 20, 200, 30);
        frame.add(Welcome);

        JLabel User = new JLabel("User Name:");
        User.setBounds(40, 70, 100, 25);
        JTextField txtUser = new JTextField();
        txtUser.setBounds(140, 70, 150, 25);
        frame.add(User);
        frame.add(txtUser);

        JLabel Pass = new JLabel("Password:");
        Pass.setBounds(40, 110, 100, 25);
        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(140, 110, 150, 25);
        frame.add(Pass);
        frame.add(txtPass);

        JButton btnSign = new JButton("Sign In");
        btnSign.setBounds(140, 150, 100, 30);
        JLabel lblMsg = new JLabel();
        lblMsg.setBounds(110, 190, 200, 25);
        frame.add(lblMsg);

        btnSign.addActionListener(e -> {
            lblMsg.setText("Sign in button pressed");
        });

        frame.add(btnSign);
        frame.setVisible(true);
    }
}