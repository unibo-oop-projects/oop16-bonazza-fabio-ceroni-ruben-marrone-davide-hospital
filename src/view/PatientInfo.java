package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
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
    private static final long serialVersionUID = -4492719116961904672L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();

    private final Float font = 20.0f;
    private final int columns = 30;
    private final int rows = 5;
    /**
     * 
     * @param patient paziente.
     */
    public PatientInfo(final Patient patient) {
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

        //Actual patient's infos, next to their respective labels
        JLabel name = new JLabel(patient.getName());
        name.setFont(labelPriority.getFont().deriveFont(font));
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel surname = new JLabel(patient.getSurname());
        surname.setFont(labelPriority.getFont().deriveFont(font));
        surname.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel codFis = new JLabel(patient.getCodfis());
        codFis.setFont(labelPriority.getFont().deriveFont(font));
        codFis.setAlignmentX(Component.LEFT_ALIGNMENT);

        Integer num = patient.getAge();
        JLabel age = new JLabel(num.toString());
        age.setFont(labelPriority.getFont().deriveFont(font));
        age.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sex = new JLabel(patient.getSex());
        sex.setFont(labelPriority.getFont().deriveFont(font));
        sex.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel disease = new JLabel(patient.getDisease());
        disease.setFont(labelPriority.getFont().deriveFont(font));
        disease.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel priority = new JLabel(patient.getPriorityName());
        priority.setFont(labelPriority.getFont().deriveFont(font));
        priority.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel doctor = new JLabel();
        doctor.setFont(labelPriority.getFont().deriveFont(font));
        doctor.setAlignmentX(Component.LEFT_ALIGNMENT);
        if (patient.getDoctor() == null) {
            doctor.setText("None");
        } else {
            doctor = new JLabel(patient.getDoctor().getName() + " " + patient.getDoctor().getSurname());
            doctor.setFont(labelPriority.getFont().deriveFont(font));
        }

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
        JButton treatPatient = new JButton("Treat patient");
        treatPatient.addActionListener(a -> {
            new TreatPatient(patient);
        });
        JButton dismiss = new JButton("Dismiss patient");
        dismiss.addActionListener(a -> {
            GUI.dismissPatient(patient);
        });

        //adding all labels with infos
        west.add(labelName);
        west.add(labelSurname);
        west.add(labelCodFis);
        west.add(labelAge);
        west.add(labelSex);
        west.add(labelDisease);
        west.add(labelPriority);
        west.add(labelDoctor);
        center.add(name);
        center.add(surname);
        center.add(codFis);
        center.add(age);
        center.add(sex);
        center.add(disease);
        center.add(priority);
        center.add(doctor);
        //south.add(log);
        south.add(new JSeparator(SwingConstants.HORIZONTAL));
        south.add(patientLog);
        south.add(scrollPane);
        south.add(patientUpdate);
        south.add(scrollPane2);
        east.add(updateLog);
        east.add(treatPatient);

        frame.setVisible(true);
        //frame.pack();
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
