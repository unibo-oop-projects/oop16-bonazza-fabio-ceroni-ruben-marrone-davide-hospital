package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.Doctor;
import model.Patient;
import model.Ward;
/**
 * 
 *
 */
public class TreatPatient extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = 5563350235022769850L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();

    /**
     * 
     * @param patient patient.
     */
    public TreatPatient(final Patient patient) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        frame.setSize(width / 3, height / 3);
        frame.setLocationByPlatform(true);
        frame.setLayout(new BorderLayout());
        frame.setTitle("Assign doctor and ward to patient");
        frame.setResizable(false);

        JPanel canvas = new JPanel();
        canvas.setLayout(new FlowLayout());
        frame.add(canvas);

        JComboBox<Doctor> doctor = new JComboBox<Doctor>();
        GUI.getDoctors().forEach(d -> {
            doctor.addItem(d);
        });
        JComboBox<Ward> ward = new JComboBox<Ward>();
        GUI.getWards().forEach(w -> {
            ward.addItem(w);
        });
        JButton confirm = new JButton("Confirm");
        confirm.addActionListener(a -> {
            try {
                GUI.assignPatient(patient, (Doctor) doctor.getSelectedItem(), (Ward) ward.getSelectedItem());
                GUI.refreshHospitalPatients();
                frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
                PatientInfo.close();
            } catch (IllegalStateException e) {
                JOptionPane.showMessageDialog(frame, e.getMessage());
            }
        });

        canvas.add(doctor);
        canvas.add(ward);
        canvas.add(confirm);
        frame.setVisible(true);
        frame.pack();
    }
}
