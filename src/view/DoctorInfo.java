package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import controller.Controller;
import controller.ControllerImpl;
import model.Doctor;
import model.DoctorImpl;
import model.Patient;
import model.PatientImpl;

/**
 * Class used to display patient info.
 *
 */
public class DoctorInfo extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = -4492719116961904672L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private JLabel labelName, labelSurname, labelCodFis, labelAge, labelSex, labelSpec;
    private JLabel name, surname, codFis, age, sex, spec;
    private final Float font = 20.0f;
    private final int columns = 30;
    private final int rows = 5;
    /**
     * 
     * @param patient paziente.
     */
    public DoctorInfo(final Doctor doctor) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        frame.setSize(width / 2, height / 2);
        frame.setLocationByPlatform(true);
        frame.setLayout(new BorderLayout());
        frame.setTitle("Patient's information");

        JPanel west = new JPanel();
        west.setLayout(new BoxLayout(west, BoxLayout.PAGE_AXIS));
        frame.add(west, BorderLayout.WEST);
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.PAGE_AXIS));
        frame.add(center, BorderLayout.CENTER);
        JPanel east = new JPanel();
        east.setLayout(new BoxLayout(east, BoxLayout.PAGE_AXIS));
        frame.add(east, BorderLayout.EAST);
        JPanel south = new JPanel();
        south.setLayout(new BoxLayout(south, BoxLayout.PAGE_AXIS));
        frame.add(south, BorderLayout.SOUTH);

        //Labels for the doctor's info
        labelName = new JLabel("Name: ");
        labelName.setFont(labelName.getFont().deriveFont(font));
        labelName.setAlignmentX(Component.RIGHT_ALIGNMENT);

        labelSurname = new JLabel("Surname: ");
        labelSurname.setFont(labelSurname.getFont().deriveFont(font));
        labelSurname.setAlignmentX(Component.RIGHT_ALIGNMENT);

        labelCodFis = new JLabel("CodFis: ");
        labelCodFis.setFont(labelCodFis.getFont().deriveFont(font));
        labelCodFis.setAlignmentX(Component.RIGHT_ALIGNMENT);

        labelAge = new JLabel("Age: ");
        labelAge.setFont(labelAge.getFont().deriveFont(font));
        labelAge.setAlignmentX(Component.RIGHT_ALIGNMENT);

        labelSex = new JLabel("Sex: ");
        labelSex.setFont(labelSex.getFont().deriveFont(font));
        labelSex.setAlignmentX(Component.RIGHT_ALIGNMENT);

        labelSpec = new JLabel("Specialization: ");
        labelSpec.setFont(labelSpec.getFont().deriveFont(font));
        labelSpec.setAlignmentX(Component.RIGHT_ALIGNMENT);

        //Actual doctor's infos, next to their respective labels
        name = new JLabel(doctor.getName());
        name.setFont(name.getFont().deriveFont(font));
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        surname = new JLabel(doctor.getSurname());
        surname.setFont(surname.getFont().deriveFont(font));
        surname.setAlignmentX(Component.LEFT_ALIGNMENT);

        codFis = new JLabel(doctor.getCodfis());
        codFis.setFont(codFis.getFont().deriveFont(font));
        codFis.setAlignmentX(Component.LEFT_ALIGNMENT);

        Integer num = doctor.getAge();
        age = new JLabel(num.toString());
        age.setFont(age.getFont().deriveFont(font));
        age.setAlignmentX(Component.LEFT_ALIGNMENT);

        sex = new JLabel(doctor.getSex());
        sex.setFont(sex.getFont().deriveFont(font));
        sex.setAlignmentX(Component.LEFT_ALIGNMENT);

        spec = new JLabel(doctor.getSpecialization());
        spec.setFont(spec.getFont().deriveFont(font));
        spec.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton fireDoctor = new JButton("Fire Doctor");
        fireDoctor.addActionListener(a -> {
            try {
                GUI.fireDoctor(doctor);
                JOptionPane.showMessageDialog(frame, "Doctor fired");getContentPane();
                frame.dispose();
            } catch (IllegalStateException e) {
                JOptionPane.showMessageDialog(frame, "Doctor still has patients");
            }
        });
        east.add(fireDoctor);
        

        //adding all labels with infos
        west.add(labelName);
        west.add(labelSurname);
        west.add(labelCodFis);
        west.add(labelAge);
        west.add(labelSex);
        west.add(labelSpec);
        center.add(name);
        center.add(surname);
        center.add(codFis);
        center.add(age);
        center.add(sex);
        center.add(spec);
        south.add(new JSeparator(SwingConstants.HORIZONTAL));

        frame.setVisible(true);
        //frame.pack();
    }

    public static void main(final  String[] args) {

        final Doctor doctor = new DoctorImpl.Builder()
                .name("D name")
                .surname("D surname")
                .codfis("5")
                .sex("Female")
                .specializ("Neurologist")
                .age(30)
                .build();
        new DoctorInfo(doctor);
    }

}