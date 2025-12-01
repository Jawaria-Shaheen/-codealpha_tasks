package lab007;
import javax.swing.*;
public class JoptionInputExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame frame = new JFrame("InputDialog Example #12"); 
		 
		String name = JOptionPane.showInputDialog(frame, "What's your name?"); 
		System.out.printf("The user's name is '%s'.\n", name); 
		} 
		 


	}


