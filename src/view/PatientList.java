package view;



import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

import model.Doctor;
/**
 * 
 *
 */
public class PatientList extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = -7559645812146745214L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();

    /**
     * 
     * @param doctor    listing all patients from this doctor.
     */
    public PatientList(final Doctor doctor) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        frame.setSize(width / 4, height / 3);
        frame.setLocationByPlatform(true);
        frame.setLayout(new BorderLayout());
        frame.setTitle("Doctor's patients");
        frame.setMinimumSize(frame.getSize());

        JPanel canvas = new JPanel();
        canvas.setLayout(new BoxLayout(canvas, BoxLayout.PAGE_AXIS));
        JScrollPane scroll = new JScrollPane(canvas);
        frame.add(scroll, BorderLayout.CENTER);

        doctor.getAssignedPatients().forEach(p -> {
            canvas.add(new JSeparator(SwingConstants.HORIZONTAL));
            canvas.add(new JLabel("Name: " + p.getName()));
            canvas.add(new JLabel("Surname: " + p.getSurname()));
            JButton info = new JButton("View info");
            info.addActionListener(b -> new PatientInfo(p, false));
            canvas.add(info);
            canvas.add(new JLabel(""));
            canvas.add(new JSeparator(SwingConstants.HORIZONTAL));
        });
        frame.setVisible(true);
    }
}
