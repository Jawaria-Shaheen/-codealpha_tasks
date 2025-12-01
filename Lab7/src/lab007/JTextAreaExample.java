package lab007;
import javax.swing.*;

public class JTextAreaExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame f = new JFrame(); 
		JTextArea area=new JTextArea("Welcome to Text Area Example"); 
		area.setBounds(10,30, 200,200);
		f.add(area); 
		 
		f.setSize(300,300); 
		f.setLayout(null); 
		f.setVisible(true); 
		} 


	}


