package lab_7;
import javax.swing.*;
import java.awt.*;
public class Task1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Form");
        frame.setSize(600,500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //closes program when X pressed

        JLabel j=new JLabel("Select Student:");
        j.setBounds(30,20,120,25);
        String names[]={"Arooj", "habiba", "Yaqoob"};
        JComboBox cb=new JComboBox(names);
        cb.setBounds(160,20,150,25);  //(x, y, width, height)
        frame.add(j);
        frame.add(cb);

        JLabel ID=new JLabel("Student ID:");
        ID.setBounds(30,60,120,25);
        JTextField txtID=new JTextField();
        txtID.setBounds(160,60,150,25);
        frame.add(ID);
        frame.add(txtID);

        JLabel FName=new JLabel("First Name:");
        FName.setBounds(30,90,120,25);
        JTextField txtFName=new JTextField();
        txtFName.setBounds(160,90,150,25);
        frame.add(FName);
        frame.add(txtFName);
        
        JLabel lblLName=new JLabel("Last Name:");
        lblLName.setBounds(30,120,120,25);
        JTextField txtLName=new JTextField();
        txtLName.setBounds(160,120,150,25);
        frame.add(lblLName);
        frame.add(txtLName);

        JLabel lblDOB=new JLabel("DOB:");
        lblDOB.setBounds(30,150,120,25);
        JTextField txtDOB=new JTextField();
        txtDOB.setBounds(160,150,150,25);
        frame.add(lblDOB);
        frame.add(txtDOB);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(30, 180, 120, 25);
        String gender[]={"Male", "Female"};
        JComboBox cbGender = new JComboBox(gender);
        cbGender.setBounds(160, 180, 150, 25);
        frame.add(lblGender);
        frame.add(cbGender);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(30, 210, 120, 25);
        JTextField txtAddress = new JTextField();
        txtAddress.setBounds(160, 210, 150, 25);
        frame.add(lblAddress);
        frame.add(txtAddress);

        JLabel lblState = new JLabel("City:");
        lblState.setBounds(30, 240, 120, 25);
        JTextField txtState = new JTextField();
        txtState.setBounds(160, 240, 150, 25);
        frame.add(lblState);
        frame.add(txtState);

        JLabel lblZip = new JLabel("Zip Code:");
        lblZip.setBounds(30, 270, 120, 25);
        JTextField txtZip = new JTextField();
        txtZip.setBounds(160, 270, 150, 25);
        frame.add(lblZip);
        frame.add(txtZip);

        JLabel lblActive=new JLabel("Active Status:");
        lblActive.setBounds(30, 300, 120, 25);
        JCheckBox chkActive=new JCheckBox();
        chkActive.setBounds(160, 300, 25, 25);
        frame.add(lblActive);
        frame.add(chkActive);

        JLabel lblFullName=new JLabel("Full Name:");
        lblFullName.setBounds(30, 330, 120, 25);
        JTextField txtFullName=new JTextField();
        txtFullName.setBounds(160, 330, 150, 25);
        frame.add(lblFullName);
        frame.add(txtFullName);

        JButton btnAdd=new JButton("Add New");
        btnAdd.setBounds(100, 370, 100, 30);
        btnAdd.setBackground(Color.green);
        JButton btnClose=new JButton("Close Form");
        btnClose.setBounds(220, 370, 120, 30);
        btnClose.setBackground(Color.pink);
        btnClose.addActionListener(e -> frame.dispose());  //closes this form
        frame.add(btnAdd);
        frame.add(btnClose);

        JButton Class=new JButton("Class Enrolled");
        Class.setBounds(370, 100, 150, 30);
        JButton Summary=new JButton("Attendance Summary");
        Summary.setBounds(370, 140, 150, 30);
        JButton Detail=new JButton("Attendance Detail");
        Detail.setBounds(370, 180, 150, 30);
        frame.add(Class);
        frame.add(Summary);
        frame.add(Detail);

        frame.setVisible(true);  //This makes your window visible on the screen.
    }
}