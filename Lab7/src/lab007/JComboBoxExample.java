package lab007;
import javax.swing.*;

public class JComboBoxExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame f=new JFrame("ComboBox Example"); 
		String country[]={"Pak","Aus","U.S.A","England","Newzealand"}; 
		JComboBox cb=new JComboBox(country); cb.setBounds(50, 50,90,20); 
		f.add(cb); 
		f.setLayout(null); 
		f.setSize(400,500); 
		f.setVisible(true); 
		} 


	}


