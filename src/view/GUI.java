package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

import controller.ControllerImpl;
import model.Doctor;

/**
 * 
 *
 */
public class GUI extends JFrame implements ActionListener {


    private static final long serialVersionUID = 1L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private JButton addPatient, addDoctor, load, save, waitPat, doctors;
    private final int gridHeight = 8;
    private final int gridWidth = 1;
    /**
     * Controller.
     */
    private static ControllerImpl controller = new ControllerImpl();

    /**
     * Costruttore.
     */
    public GUI() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setSize(width / 2, height / 2);
        frame.setLocationByPlatform(true);
        frame.setTitle("Main view");
        frame.setLayout(new BorderLayout());

        JPanel box = new JPanel();
        box.setLayout(new GridLayout(gridHeight, gridWidth));
        JPanel west = new JPanel(new GridBagLayout());
        frame.add(west, BorderLayout.WEST);
        west.add(box);
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.PAGE_AXIS));
        JScrollPane scroll = new JScrollPane(center);
        frame.add(scroll, BorderLayout.CENTER);

        addPatient = new JButton("Add patient");
        addPatient.addActionListener(this);
        addDoctor = new JButton("Add doctor");
        addDoctor.addActionListener(this);
        JSeparator separator = new JSeparator();
        load = new JButton("Load");
        load.addActionListener(this);
        save = new JButton("Save");
        save.addActionListener(this);
        waitPat = new JButton("Waiting room patients");
        waitPat.addActionListener(a -> {
            center.removeAll();
            try {
                controller.getWaitingPatients().forEach(p -> {
                    center.add(new JLabel("Name: " + p.getName()));
                    center.add(new JLabel("Surname: " + p.getSurname()));
                    JButton info = new JButton("View info");
                    info.addActionListener(b -> new PatientInfo(p));
                    center.add(info);
                    center.add(new JLabel(""));
                    center.add(new JSeparator(SwingConstants.HORIZONTAL));
                });
                center.revalidate();
            } catch (IllegalStateException e) {
                JOptionPane.showMessageDialog(frame, "No patients in waiting room");
                center.revalidate();
            }
        });
        doctors = new JButton("Doctors list");
        doctors.addActionListener(a -> {
            center.removeAll();
            center.repaint();
            center.revalidate();
            try {
                controller.getDoctors().forEach(p -> {
                    center.add(new JLabel("Name: " + p.getName()));
                    center.add(new JLabel("Surname: " + p.getSurname()));
                    JButton info = new JButton("View info");
                    info.addActionListener(b -> new DoctorInfo(p));
                    center.add(info);
                    center.add(new JLabel(""));
                    center.add(new JSeparator(SwingConstants.HORIZONTAL));
                });
                center.revalidate();
            } catch (IllegalStateException e) {
                JOptionPane.showMessageDialog(frame, "No doctors in the hospital");
                center.revalidate();
            }
        });


        box.add(load);
        box.add(save);
        box.add(separator);
        box.add(addPatient);
        box.add(addDoctor);
        box.add(waitPat);
        box.add(doctors);
        
        frame.setVisible(true);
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
        if (event.getSource() == addPatient) {
            new AddPatientGUI();
        } else if (event.getSource() == addDoctor) {
            new AddDoctorGUI();
        } else if (event.getSource() == load) {
            JFileChooser fc = new JFileChooser();
            fc.showOpenDialog(this);
            try {
                controller.load(fc.getSelectedFile().toString()); //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<    exceptions to be handled
            } catch (FileNotFoundException e) {
               System.out.println("File not found");
            } catch (ClassNotFoundException e) {
                System.out.println("Class not found");
            } catch (IOException e) {
                System.out.println("IO Exception");
            } catch (Exception e) {
               System.out.println("Other Exceptions");
            }
        } else if (event.getSource() == save) {
            JFileChooser fc = new JFileChooser();
            fc.showSaveDialog(this);
            try {
                controller.save(fc.getSelectedFile().toString());
            } catch (IOException e) {
                System.out.println("IO Exception");
            }
            System.out.println(fc.getSelectedFile().toString());
        }
    }
    /**
     * 
     * @param name nome.
     * @param surname cognome.
     * @param codFis codice fiscale.
     * @param sex sesso.
     * @param disease malattia.
     * @param age età.
     * @param priority priorità.
     */
    public static void createPatient(final String name, final String surname, final String codFis, final String sex,
                                     final String disease, final int age, final String priority) {
        controller.createPatient(name, surname, codFis, sex, disease, age, priority);
    }
    /**
     * 
     * @param name nome.
     * @param surname cognome.
     * @param codFis codice fiscale.
     * @param sex sesso.
     * @param age età.
     * @param specialization specializzazione.
     */
    public static void createDoctor(final String name, final String surname, final String codFis, final String sex,
                                    final int age, final String specialization) {
        controller.createDoctor(name, surname, codFis, age, sex, specialization);
    }
    /**
     * 
     * @param doctor doctor.
     */
    public static void fireDoctor(final Doctor doctor) {
        controller.fireDoctor(doctor);
    }


}

