package lab007;
import javax.swing.*;

public class JavaButtonExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame f=new JFrame("Button Example"); 
		JButton b=new JButton("Click Here"); 
		b.setBounds(50,100,90,100); // x axis ,y axis width height of Button 
		f.add(b); // adding Button to Jframe 
		f.setSize(400,400); // Window width and Height 
		f.setLayout(null); 
		f.setVisible(true); 


	}

}
