package lab007;
import javax.swing.*;

public class JTableExample {
	public static void main(String[] args) {
		JFrame f=new JFrame(); 
		String data[][]={ {"101","shery","670000"}, 
		{"102","Aamir","780000"}, 
		{"101","imran","700000"}}; 
		String column[]={"ID","NAME","SALARY"}; JTable jt=new JTable(data,column); jt.setBounds(30,40,200,300); JScrollPane sp=new JScrollPane(jt); f.add(sp); 
		f.setSize(300,400); 
		f.setVisible(true); } 

	}


