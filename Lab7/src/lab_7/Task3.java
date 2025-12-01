package lab_7;
import javax.swing.*;
import java.awt.*;
public class Task3 {
    public static void main(String[] args) {
        JFrame frame=new JFrame("Calculator");
        frame.setSize(600, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField display=new JTextField();
        display.setBounds(20, 20, 540, 30);
        frame.add(display);

        String[][] buttons = {
            {"7", "8", "9", "/", "sqrt", "x^2", "sin", "asin"},
            {"4", "5", "6", "*", "%" ,"x^3", "cos", "acos"},
            {"1", "2", "3", "-", "1/x", "x^n", "tan", "atan"},
            {"0", "+/-", ".", "+", "Log", "x!", "PI", "CE"},
            {"Get Value", "=", "RND", "ABS"}
        };

        int y=60; // starting Y position for the first row
        for(int row=0;row < buttons.length;row++) {
            int x=20; // start at the left edge for each row
            for(int col=0;col < buttons[row].length;col++) {
                JButton btn=new JButton(buttons[row][col]);
                btn.setBounds(x, y, 90, 30);  //90 width 30 height
                frame.add(btn);
                x +=65; // move to the right for next button
            }
            y +=35; // move down for the next row
        }

        frame.setVisible(true);
    }
}