package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.OperatingRoom;
import model.Patient;

/**
 * 
 *
 */
public class OperatePatient extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = -6650979307710774425L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private final Float font = 15.0f;

    /**
     * 
     * @param patient patient to assign.
     */
    public OperatePatient(final Patient patient) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        frame.setSize(width / 3, height / 3);
        frame.setLocationByPlatform(true);
        frame.setLayout(new BorderLayout());
        frame.setTitle("Assign patient to an operating room");
        frame.setMinimumSize(frame.getSize());

        JPanel canvas = new JPanel();
        canvas.setLayout(new FlowLayout());
        frame.add(canvas);

        JLabel label = new JLabel("Selezionare sala operatoria: ");
        label.setFont(label.getFont().deriveFont(font));
        canvas.add(label);

        JComboBox<OperatingRoom> rooms = new JComboBox<OperatingRoom>();
        canvas.add(rooms);
        try {
            GUI.getFreeOperatingRooms().forEach(r -> {
                rooms.addItem(r);
            });
        } catch (IllegalStateException e) {
            //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
            frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }

        JButton confirm = new JButton("Confirm");
        confirm.addActionListener(a -> {
            try {
                GUI.startOperation(patient, (OperatingRoom) rooms.getSelectedItem());
                PatientInfo.refreshData(); //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
                frame.dispose();
            } catch (IllegalStateException e) {
                JOptionPane.showMessageDialog(frame, e.getMessage());
                frame.dispose();
            }
        });
        canvas.add(confirm);
        frame.pack();
        frame.setVisible(true);
    }

}
