package view;

import java.awt.BorderLayout;
//import java.awt.Dimension;
//import java.awt.Toolkit;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AddPatientGUI extends JFrame{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1950120880146044222L;
	//private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    //private int width = (int) screenSize.getWidth();
    //private int height = (int) screenSize.getHeight();
	
	public AddPatientGUI() {
		JFrame frame = new JFrame();
    	frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    	frame.setSize(450, 350);
    	frame.setLocationByPlatform(true);
    	
    	frame.setLayout(new BorderLayout());
    	
    	JLabel a1 = new JLabel("Insert name");
    	JTextField b1 = new JTextField();
    	JLabel a2 = new JLabel("Insert surname");
    	JTextField b2 = new JTextField();
    	JLabel a3 = new JLabel("Insert codFis");
    	JTextField b3 = new JTextField();
    	JLabel a4 = new JLabel("Insert age");
    	JTextField b4 = new JTextField();
    	JLabel a5 = new JLabel("Insert sex");
    	JTextField b5 = new JTextField();
    	JLabel a6 = new JLabel("Insert disease");
    	JTextField b6 = new JTextField();
    	JLabel a7 = new JLabel("Insert priority");
    	JTextField b7 = new JTextField();
    	
    	JButton c1 = new JButton("Confirm");
    	c1.addActionListener(e -> {
    	});
    	
    	JPanel canvas = new JPanel();
    	frame.add(BorderLayout.CENTER, canvas);
    	canvas.setLayout(new BoxLayout(canvas, BoxLayout.PAGE_AXIS));
    	
    	canvas.add(a1);
    	canvas.add(b1);
    	canvas.add(a2);
    	canvas.add(b2);
    	canvas.add(a3);
    	canvas.add(b3);
    	canvas.add(a4);
    	canvas.add(b4);
    	canvas.add(a5);
    	canvas.add(b5);
    	canvas.add(a6);
    	canvas.add(b6);
    	canvas.add(a7);
    	canvas.add(b7);
    	canvas.add(c1);
    	
    	frame.setVisible(true);
    	//frame.pack();
	}
}
