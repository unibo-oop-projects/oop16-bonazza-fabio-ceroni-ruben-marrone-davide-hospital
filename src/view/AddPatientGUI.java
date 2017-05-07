package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * GUI opens window to add a patient.
 *
 */
public class AddPatientGUI extends JFrame implements ActionListener {

    private static final long serialVersionUID = -1950120880146044222L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private final Float font = 20.0f;

    private JLabel l1;
    private JLabel l2;
    private JLabel l3;
    private JLabel l4;
    private JLabel l5;
    private JLabel l6;
    private JLabel l7;
    private JTextField t1;
    private JTextField t2;
    private JTextField t3;
    private JTextField t4;
    private JTextField t5;
    private JTextField t6;
    private JTextField t7;
    private JButton confirm;

    /**
     * GUI constructor.
     */
    public AddPatientGUI() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        frame.setSize(width / 3, height / 3);
        frame.setLocationByPlatform(true);
        frame.setLayout(new BorderLayout());
        frame.setTitle("Insert patient info");

        l1 = new JLabel("Insert name");
        l1.setFont(l1.getFont().deriveFont(font));
        t1 = new JTextField();

        l2 = new JLabel("Insert surname");
        l2.setFont(l1.getFont().deriveFont(font));
        t2 = new JTextField();

        l3 = new JLabel("Insert codFis");
        l3.setFont(l1.getFont().deriveFont(font));
        t3 = new JTextField();

        l4 = new JLabel("Insert age");
        l4.setFont(l1.getFont().deriveFont(font));
        t4 = new JTextField();

        l5 = new JLabel("Insert sex");
        l5.setFont(l1.getFont().deriveFont(font));
        t5 = new JTextField();

        l6 = new JLabel("Insert disease");
        l6.setFont(l1.getFont().deriveFont(font));
        t6 = new JTextField();

        l7 = new JLabel("Insert priority");
        l7.setFont(l1.getFont().deriveFont(font));
        t7 = new JTextField();

        confirm = new JButton("Confirm");
        confirm.addActionListener(this);

        JPanel canvas = new JPanel();
        frame.add(canvas, BorderLayout.CENTER);
        canvas.setLayout(new BoxLayout(canvas, BoxLayout.PAGE_AXIS));
        JPanel canvas2 = new JPanel();
        frame.add(canvas2,  BorderLayout.EAST);
        canvas2.setLayout(new FlowLayout());

        canvas.add(l1);
        canvas.add(t1);
        canvas.add(l2);
        canvas.add(t2);
        canvas.add(l3);
        canvas.add(t3);
        canvas.add(l4);
        canvas.add(t4);
        canvas.add(l5);
        canvas.add(t5);
        canvas.add(l6);
        canvas.add(t6);
        canvas.add(l7);
        canvas.add(t7);
        canvas2.add(confirm);
        //canvas.add(confirm);

        frame.setVisible(true);
        frame.pack();
    }

    @Override
    public void actionPerformed(final ActionEvent event) {
        if (event.getSource() == confirm) {
            System.out.println("Confirmed");
        }
    }
}
