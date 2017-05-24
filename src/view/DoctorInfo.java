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
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

import model.Doctor;

/**
 * Class used to display patient info.
 *
 */
public class DoctorInfo extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = -5523009296715416759L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private final Float font = 20.0f;
    /**
     * 
     * @param doctor dottore.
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
        JLabel labelName = new JLabel("Name: ");
        labelName.setFont(labelName.getFont().deriveFont(font));
        labelName.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel labelSurname = new JLabel("Surname: ");
        labelSurname.setFont(labelSurname.getFont().deriveFont(font));
        labelSurname.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel labelCodFis = new JLabel("CodFis: ");
        labelCodFis.setFont(labelCodFis.getFont().deriveFont(font));
        labelCodFis.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel labelAge = new JLabel("Age: ");
        labelAge.setFont(labelAge.getFont().deriveFont(font));
        labelAge.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel labelSex = new JLabel("Sex: ");
        labelSex.setFont(labelSex.getFont().deriveFont(font));
        labelSex.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel labelSpec = new JLabel("Specialization: ");
        labelSpec.setFont(labelSpec.getFont().deriveFont(font));
        labelSpec.setAlignmentX(Component.RIGHT_ALIGNMENT);

        //Actual doctor's infos, next to their respective labels
        JLabel name = new JLabel(doctor.getName());
        name.setFont(name.getFont().deriveFont(font));
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel surname = new JLabel(doctor.getSurname());
        surname.setFont(surname.getFont().deriveFont(font));
        surname.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel codFis = new JLabel(doctor.getCodfis());
        codFis.setFont(codFis.getFont().deriveFont(font));
        codFis.setAlignmentX(Component.LEFT_ALIGNMENT);

        Integer num = doctor.getAge();
        JLabel age = new JLabel(num.toString());
        age.setFont(age.getFont().deriveFont(font));
        age.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sex = new JLabel(doctor.getSex());
        sex.setFont(sex.getFont().deriveFont(font));
        sex.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel spec = new JLabel(doctor.getSpecialization());
        spec.setFont(spec.getFont().deriveFont(font));
        spec.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton fireDoctor = new JButton("Fire Doctor");
        fireDoctor.addActionListener(a -> {
            try {
                GUI.fireDoctor(doctor);
                JOptionPane.showMessageDialog(frame, "Doctor fired");
                frame.dispose();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Doctor still has patients");
            }
        });

        if (doctor.getAssignedPatients() != null) {
            doctor.getAssignedPatients().forEach(p -> {
                south.add(new JLabel("Assigned patients:"));
                south.add(new JSeparator(SwingConstants.HORIZONTAL));
                south.add(new JLabel("Name: " + p.getName()));
                south.add(new JLabel("Surname: " + p.getSurname()));
                /*JButton info = new JButton("View info");
                info.addActionListener(b -> new DoctorInfo(p));
                center.add(info);*/
                south.add(new JLabel(""));
                south.add(new JSeparator(SwingConstants.HORIZONTAL));
            });
        } else {
            south.add(new JLabel("No patients assigned yet"));
        }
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
    }
}