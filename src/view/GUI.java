package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * 
 *
 */
public class GUI extends JFrame {


    private static final long serialVersionUID = 1L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();

    /**
     * Costruttore.
     */
    public GUI() {
    	
    	JFrame frame = new JFrame();
    	frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
    	frame.setSize(width / 2, height / 2);
    	frame.setLocationByPlatform(true);
    	frame.setVisible(true);
    	frame.setTitle("Main view");
    	
    	JPanel canvas = new JPanel(new BorderLayout());
    	frame.add(canvas);
    	
    	JButton b1 = new JButton("Add patient");
    	b1.addActionListener(e -> new AddPatientGUI());
    	canvas.add(b1, BorderLayout.NORTH);

    	
    	
    	/*
        this.setSize(width / 2, height / 2);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);

        JPanel canvas = new JPanel(new BorderLayout());

        this.getContentPane().setLayout(new BorderLayout());*/

    }

    /**
     * 
     * @param args parametro.
     */
    public static void main(final  String[] args) {
        new GUI();
    }
}
