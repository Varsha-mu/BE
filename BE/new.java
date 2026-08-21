import javax.swing.*;

class SimpleFormC{
	public static void main(String args[]) {
		JFrame frame = new JFrame("Student Form");
		frame.setSize(400,300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(null);
		
		JLabel nameLabel = new JLabel("Name: ");
		nameLabel.setBounds(50,30,100,30);
		frame.add(nameLabel);
		
		JTextField nameField = new JTextField();
		nameField.setBounds(150,30,150,30);
		frame.add(nameField);
		
		JLabel idLabel = new JLabel("ID: ");
		idLabel.setBounds(50,80,100,30);
		frame.add(idLabel);
		
		JTextField idField = new JTextField();
		idField.setBounds(150,80,150,30);
		frame.add(idField);
		
		JLabel deptLabel = new JLabel("Department: ");
		deptLabel.setBounds(50,130,100,30);
		frame.add(deptLabel);
		
		JTextField deptField = new JTextField();
		deptField.setBounds(150,130,150,30);
		frame.add(deptField);
		
		JButton submit = new JButton("Submit");
		submit.setBounds(150,200,100,30);
		frame.add(submit);
		
		frame.setVisible(true);
	}
}
