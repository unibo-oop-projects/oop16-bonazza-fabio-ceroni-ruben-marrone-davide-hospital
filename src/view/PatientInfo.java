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

import model.Patient;

/**
 * Class used to display patient info.
 *
 */
public class PatientInfo extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = 1931346120164612219L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();

    private static JFrame frame;
    private final Float font = 20.0f;
    private final int columns = 30;
    private final int rows = 5;
    /**
     * 
     * @param patient paziente.
     * @param waiting if the patient in in waiting room or already in the hospital.
     */
    public PatientInfo(final Patient patient, final boolean waiting) {
        frame = new JFrame();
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

        //Labels for the patient's info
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

        JLabel labelDisease = new JLabel("Disease: ");
        labelDisease.setFont(labelDisease.getFont().deriveFont(font));
        labelDisease.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel labelPriority = new JLabel("Priority: ");
        labelPriority.setFont(labelPriority.getFont().deriveFont(font));
        labelPriority.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel labelDoctor = new JLabel("Doctor: ");
        labelDoctor.setFont(labelPriority.getFont().deriveFont(font));
        labelDoctor.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel labelOperated = new JLabel("Is being operated: ");
        labelOperated.setFont(labelOperated.getFont().deriveFont(font));
        labelOperated.setAlignmentX(Component.RIGHT_ALIGNMENT);

        //Actual patient's infos, next to their respective labels
        JLabel name = new JLabel(patient.getName());
        name.setFont(name.getFont().deriveFont(font));
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel surname = new JLabel(patient.getSurname());
        surname.setFont(surname.getFont().deriveFont(font));
        surname.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel codFis = new JLabel(patient.getCodfis());
        codFis.setFont(codFis.getFont().deriveFont(font));
        codFis.setAlignmentX(Component.LEFT_ALIGNMENT);

        Integer num = patient.getAge();
        JLabel age = new JLabel(num.toString());
        age.setFont(age.getFont().deriveFont(font));
        age.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sex = new JLabel(patient.getSex());
        sex.setFont(sex.getFont().deriveFont(font));
        sex.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel disease = new JLabel(patient.getDisease());
        disease.setFont(disease.getFont().deriveFont(font));
        disease.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel priority = new JLabel(patient.getPriorityName());
        priority.setFont(priority.getFont().deriveFont(font));
        priority.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel doctor = new JLabel();
        doctor.setAlignmentX(Component.LEFT_ALIGNMENT);
        if (patient.getDoctor() == null) {
            doctor.setText("None");
        } else {
            doctor = new JLabel(patient.getDoctor().getName() + " " + patient.getDoctor().getSurname());
        }
        doctor.setFont(doctor.getFont().deriveFont(font));

        JLabel operated = new JLabel();
        if (patient.isBeingOperated()) {
            operated.setText("Yes");
        } else {
            operated.setText("No");
        }
        operated.setFont(operated.getFont().deriveFont(font));
        operated.setAlignmentX(Component.LEFT_ALIGNMENT);

        //JSeparator sep = new JSeparator();

        JLabel patientLog = new JLabel("Patient's Log");
        patientLog.setFont(labelPriority.getFont().deriveFont(font));
        JTextArea log = new JTextArea();
        log.setColumns(columns);
        log.setRows(rows);
        log.setText(patient.getLog());
        log.setLineWrap(true);
        log.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(log);
        JTextArea logUpdate = new JTextArea();
        logUpdate.setColumns(columns);
        logUpdate.setRows(rows);
        logUpdate.setLineWrap(true);
        JScrollPane scrollPane2 = new JScrollPane(logUpdate);
        JLabel patientUpdate = new JLabel("Log Update");
        patientUpdate.setFont(labelPriority.getFont().deriveFont(font));

        JButton updateLog = new JButton("Update Log");
        updateLog.addActionListener(a -> {
            if (!logUpdate.getText().equals("")) {
                patient.updateLog(logUpdate.getText());
                log.setText(patient.getLog());
                logUpdate.setText(null);
            }
        });
        JButton dismiss = new JButton("Dismiss patient");
        dismiss.addActionListener(a -> {
            GUI.dismissPatient(patient);
            frame.dispose();
        });
        if (waiting) {
            JButton treatPatient = new JButton("Treat patient");
            treatPatient.addActionListener(a -> {
                try {
                    new TreatPatient(patient);
                } catch (IllegalStateException e) {
                    JOptionPane.showMessageDialog(frame, "No doctors in the hospital");
                }
            });
            east.add(treatPatient);
        } else {
            JButton operate = new JButton("Assign operating room");
            operate.addActionListener(a -> {
                new OperatePatient(patient);
            });
            east.add(operate);
        }

        //adding all labels with infos
        west.add(labelName);
        west.add(labelSurname);
        west.add(labelCodFis);
        west.add(labelAge);
        west.add(labelSex);
        west.add(labelDisease);
        west.add(labelPriority);
        west.add(labelDoctor);
        west.add(labelOperated);
        center.add(name);
        center.add(surname);
        center.add(codFis);
        center.add(age);
        center.add(sex);
        center.add(disease);
        center.add(priority);
        center.add(doctor);
        center.add(operated);
        //south.add(log);
        south.add(new JSeparator(SwingConstants.HORIZONTAL));
        south.add(patientLog);
        south.add(scrollPane);
        south.add(patientUpdate);
        south.add(scrollPane2);
        east.add(updateLog);
        east.add(dismiss);

        frame.setVisible(true);
        //frame.pack();
    }
    /**
     * method for remotely closing this window.
     */
    public static void close() {
        frame.dispose();
    }
/*
    public static void main(final  String[] args) {
       //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<to be removed
        final Patient patient = new PatientImpl.Builder()
                .name("")
                .surname("A cognome")
                .codfis("2")
                .sex("Maschio")
                .disease("")
                .age(20)
                .priority("PROVA")
                .build();
        patient.updateLog("Test 1");

        final Doctor doctor = new DoctorImpl.Builder()
                .name("D name")
                .surname("D surname")
                .codfis("5")
                .sex("Femmina")
                .specializ("Otorinolaringoiatra")
                .age(30)
                .build();

        patient.setDoctor(doctor);
        new PatientInfo(patient);
    }*/

}
