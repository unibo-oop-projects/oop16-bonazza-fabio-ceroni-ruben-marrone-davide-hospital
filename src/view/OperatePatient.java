package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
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
    private List<OperatingRoom> lista = new ArrayList<>();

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

        JPanel canvas = new JPanel();
        canvas.setLayout(new FlowLayout());
        frame.add(canvas);

        JComboBox<OperatingRoom> rooms = new JComboBox<OperatingRoom>();
        try {
            GUI.getOperatingRooms().forEach(a -> {
                lista.add(a);
            });
            lista.forEach(a -> {
                if (a.getPatient() == null) {
                    rooms.addItem(a);
                }
            });
            if (!lista.isEmpty()) {
                canvas.add(rooms);
                frame.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(frame, "No operating rooms available at the moment");
                frame.dispose();
            }
        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(frame, "No operating rooms in the hospital");
            frame.dispose();
        }
        JButton confirm = new JButton("Confirm");
        confirm.addActionListener(a -> {
            GUI.startOperation(patient, (OperatingRoom) rooms.getSelectedItem());
            PatientInfo.close();
            frame.dispose();
        });
        canvas.add(confirm);
    }

}
