package view;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * 
 *
 */
public class GUI extends JFrame implements ActionListener {


    private static final long serialVersionUID = 1L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private JButton button1;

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

        JPanel canvas = new JPanel();
        canvas.setLayout(new BoxLayout(canvas, BoxLayout.PAGE_AXIS));
        frame.add(canvas);

        button1 = new JButton("Add patient");
        button1.addActionListener(this);
        canvas.add(button1);
    }

    /**
     * 
     * @param args parametro.
     */
    public static void main(final  String[] args) {
        new GUI();
    }

    @Override
    public void actionPerformed(final ActionEvent event) {
        if (event.getSource() == button1) {
            new AddPatientGUI();
        }
    }
}

