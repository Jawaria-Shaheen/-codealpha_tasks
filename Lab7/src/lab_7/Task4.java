package lab_7;
import javax.swing.*;
import java.awt.*;
public class Task4 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Junk Food Corner");
        frame.setSize(600, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Junk Food Corner");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(200, 20, 250, 30);
        frame.add(title);

        // Left labels
        JLabel lblBill = new JLabel("Bill No.");
        lblBill.setBounds(50, 70, 100, 25);
        frame.add(lblBill);
        JTextField txtBill = new JTextField();
        txtBill.setBounds(170, 70, 150, 25);
        frame.add(txtBill);

        JLabel lblCustomer = new JLabel("Customer Name:");
        lblCustomer.setBounds(50, 100, 120, 25);
        frame.add(lblCustomer);
        JTextField txtCustomer = new JTextField();
        txtCustomer.setBounds(170, 100, 150, 25);
        frame.add(txtCustomer);

        JLabel lblQty = new JLabel("Qty:");
        lblQty.setBounds(50, 130, 100, 25);
        frame.add(lblQty);
        JTextField txtQty = new JTextField();
        txtQty.setBounds(170, 130, 150, 25);
        frame.add(txtQty);
        
        JCheckBox chkHappy = new JCheckBox("Happy Hours");
        chkHappy.setBounds(50, 160, 150, 25);
        frame.add(chkHappy);

        // Category section
        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setBounds(350, 70, 100, 25);
        frame.add(lblCategory);

        JRadioButton r1 = new JRadioButton("Burger");
        r1.setBounds(420, 70, 100, 25);
        JRadioButton r2 = new JRadioButton("Pizza");
        r2.setBounds(420, 100, 100, 25);
        JRadioButton r3 = new JRadioButton("Sandwich");
        r3.setBounds(420, 130, 100, 25);

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);

        frame.add(r1);
        frame.add(r2);
        frame.add(r3);

        // Buttons
        JButton btnCalc = new JButton("Calculate");
        btnCalc.setBounds(100, 210, 100, 30);
        frame.add(btnCalc);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(230, 210, 100, 30);
        frame.add(btnClear);

        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(360, 210, 100, 30);
        btnExit.addActionListener(e -> frame.dispose());
        frame.add(btnExit);

        // Totals
        JLabel lblTotal = new JLabel("Total Amt:");
        lblTotal.setBounds(50, 260, 100, 25);
        frame.add(lblTotal);
        JTextField txtTotal = new JTextField();
        txtTotal.setBounds(150, 260, 100, 25);
        frame.add(txtTotal);

        JLabel lblVat = new JLabel("VAT:");
        lblVat.setBounds(300, 260, 50, 25);
        frame.add(lblVat);
        JTextField txtVat = new JTextField();
        txtVat.setBounds(350, 260, 100, 25);
        frame.add(txtVat);

        JLabel lblNet = new JLabel("Net Amt Payable:");
        lblNet.setBounds(50, 300, 150, 25);
        frame.add(lblNet);
        JTextField txtNet = new JTextField();
        txtNet.setBounds(200, 300, 150, 25);
        frame.add(txtNet);

        frame.setVisible(true);
    }
}