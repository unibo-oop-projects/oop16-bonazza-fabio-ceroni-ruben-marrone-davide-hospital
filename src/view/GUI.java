package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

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
import model.OperatingRoom;
import model.Patient;
import model.Ward;
import util.Enums;

/**
 * 
 *
 */
public class GUI extends JFrame implements ActionListener {
    /**
     * 
     */
    private static final long serialVersionUID = 737862318607157490L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private JButton addPatient, addDoctor, load, save;
    private static JButton waitPat, doctors, hosPat, opRooms;
    private static JFrame frame;
    private static JPanel box, west, center;
    private JScrollPane scroll;
    private final int gridHeight = 10;
    private final int gridWidth = 1;
    private final Float font = 25.0f;
    private final Float font2 = 15.0f;
    private final int wardRooms = 20;
    private final Color orange = new Color(180, 80, 220);
    private final Color green = new Color(30, 140, 30);
    /**
     * Controller.
     */
    private static ControllerImpl controller = new ControllerImpl();

    /**
     * Costruttore.
     */
    public GUI() {
        frame = new JFrame();
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setSize(width / 2, height / 2);
        frame.setLocationByPlatform(true);
        frame.setTitle("Main view");
        frame.setLayout(new BorderLayout());
        frame.setMinimumSize(frame.getSize());

        box = new JPanel();
        box.setLayout(new GridLayout(gridHeight, gridWidth));
        west = new JPanel(new GridBagLayout());
        frame.add(west, BorderLayout.WEST);
        west.add(box);
        center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.PAGE_AXIS));
        scroll = new JScrollPane(center);
        frame.add(scroll, BorderLayout.CENTER);

        addPatient = new JButton("Add patient");
        addPatient.addActionListener(this);
        addDoctor = new JButton("Add doctor");
        addDoctor.addActionListener(this);
        JSeparator sep1 = new JSeparator();
        load = new JButton("Load");
        load.addActionListener(this);
        save = new JButton("Save");
        save.addActionListener(this);
        JSeparator sep2 = new JSeparator();
        waitPat = new JButton("List waiting patients");
        waitPat.addActionListener(this);
        doctors = new JButton("List doctors");
        doctors.addActionListener(this);
        hosPat = new JButton("List hospital patients");
        hosPat.addActionListener(this);
        opRooms = new JButton("List operating rooms");
        opRooms.addActionListener(this);

        box.add(load);
        box.add(save);
        box.add(sep1);
        box.add(addPatient);
        box.add(addDoctor);
        box.add(sep2);
        box.add(waitPat);
        box.add(doctors);
        box.add(hosPat);
        box.add(opRooms);
        for (String elem : Enums.WardTypes.getWardNames()) {
            controller.createWard(elem, wardRooms);
        }
        /*
        controller.createWard(Enums.WardTypes.MEDICINE.getNome(), wardRooms);
        controller.createWard(Enums.WardTypes.GINECOLOGY.getNome(), wardRooms);
        controller.createWard(Enums.WardTypes.CARDIOLOGY.getNome(), wardRooms);
        controller.createWard(Enums.WardTypes.ORTOPEDICS.getNome(), wardRooms);
        controller.createWard(Enums.WardTypes.PEDIATRICS.getNome(), wardRooms);*/
        controller.createOperatingRoom("Sala 1");
        controller.createOperatingRoom("Sala 2");

        frame.setVisible(true);
    }

    /**
     * 
     * @param args parametro.
     */
    public static void main(final  String[] args) {
        new GUI();
    }

    /* (non-Javadoc)
     * @see view.GUI#actionPerformed(java.awt.event.ActionEvent)
     */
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
                this.refreshWait();
            } catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(frame, "File not found");
            } catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(frame, "Class not found");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(frame, "I/O Error");
            } catch (NullPointerException e) {
                //Filechooser was closed with no file selected.
            }
        } else if (event.getSource() == save) {
            JFileChooser fc = new JFileChooser();
            fc.showSaveDialog(this);
            try {
                controller.save(fc.getSelectedFile().toString());
            } catch (IOException e) {
                System.out.println("IO Exception");
            } catch (NullPointerException e) {
                //saving aborted
            }
        } else if (event.getSource() == waitPat) {
            this.refreshWait();
        } else if (event.getSource() == doctors) {
            this.refreshDoc();
        } else if (event.getSource() == hosPat) {
            this.refreshHosPat();
        } else if (event.getSource() == opRooms) {
            this.refreshOpRooms();
        }
    }

    /**
     * Private method used to refresh waiting patients list on main GUI.
     */
    private void refreshWait() {
        center.removeAll();
        center.repaint();
        try {
            JLabel l = new JLabel("Waiting room patients list:");
            l.setFont(l.getFont().deriveFont(font2));
            center.add(l);
            center.add(new JSeparator(SwingConstants.HORIZONTAL));
            controller.getWaitingPatients().forEach(p -> {
                center.add(new JLabel("Name: " + p.getName()));
                center.add(new JLabel("Surname: " + p.getSurname()));
                JLabel prio = new JLabel("Priority: " + p.getPriorityName());
                prio.setOpaque(true);
                //prio.setBackground(Color.BLACK);
                center.add(prio);
                if (p.getPriorityLevel() == 3) {
                    prio.setForeground(Color.RED);
                } else if (p.getPriorityLevel() == 2) {
                    prio.setForeground(orange);
                } else if (p.getPriorityLevel() == 1) {
                    prio.setForeground(green);
                }
                JButton info = new JButton("View info");
                info.addActionListener(b -> new PatientInfo(p, true));
                center.add(info);
                center.add(new JLabel(""));
                center.add(new JSeparator(SwingConstants.HORIZONTAL));
            });
            center.revalidate();
        } catch (IllegalStateException e) {
            center.removeAll();
            center.repaint();
            center.add(new JLabel(e.getMessage()));
            center.revalidate();
        }
    }
    /**
     * Public method to refresh waiting patients list on main GUI.
     */
    public static void refreshWaiting() {
        waitPat.doClick();
    }
    /**
     * Private method to refresh doctors list.
     */
    private void refreshDoc() {
        center.removeAll();
        center.repaint();
        try {
            JLabel l = new JLabel("Doctors list:");
            l.setFont(l.getFont().deriveFont(font2));
            center.add(l);
            center.add(new JSeparator(SwingConstants.HORIZONTAL));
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
            center.removeAll();
            center.repaint();
            center.add(new JLabel(e.getMessage()));
            center.revalidate();
        }
    }
    /**
     * Public method to refresh doctors list.
     */
    public static void refreshDoctors() {
        doctors.doClick();
    }
    /**
     * Private method to refresh hospital patients list.
     */
    private void refreshHosPat() {
        center.removeAll();
        center.repaint();
        try {
            controller.getWards().forEach(w -> {
                center.add(new JLabel());
                center.add(new JSeparator(SwingConstants.HORIZONTAL));
                JLabel l = new JLabel(w.toString());
                l.setFont(l.getFont().deriveFont(font));
                center.add(l);
                center.add(new JSeparator(SwingConstants.HORIZONTAL));
                w.getOccupiedRooms().forEach((n, p) -> {
                    center.add(new JLabel("Name: " + p.getName()));
                    center.add(new JLabel("Surname: " + p.getSurname()));
                    center.add(new JLabel("Room: " + n.toString()));
                    JButton info = new JButton("View info");
                    info.addActionListener(b -> new PatientInfo(p, false));
                    center.add(info);
                    center.add(new JLabel(""));
                    center.add(new JSeparator(SwingConstants.HORIZONTAL));
                });
            });
            center.revalidate();
        } catch (IllegalStateException e) {
            center.removeAll();
            center.repaint();
            center.add(new JLabel(e.getMessage()));
            center.revalidate();
        }
    }
    /**
     * Public methos to refresh hospital patients list.
     */
    public static void refreshHospitalPatients() {
        hosPat.doClick();
    }
    /**
     * Private method to refresh operating rooms list.
     */
    private void refreshOpRooms() {
        center.removeAll();
        center.repaint();
        try {
            JLabel t = new JLabel("Operating rooms list:");
            t.setFont(t.getFont().deriveFont(font2));
            center.add(t);
            center.add(new JSeparator(SwingConstants.HORIZONTAL));
            center.add(new JSeparator(SwingConstants.HORIZONTAL));
            controller.getOperatingRooms().forEach(r -> {
                JLabel l = new JLabel("Name: " + r.getName());
                l.setFont(l.getFont().deriveFont(font / 2));
                center.add(l);
                if (r.getPatient() != null) {
                    center.add(new JLabel("Current patient: " + r.getPatient().getName() + " " + r.getPatient().getSurname()));
                    center.add(new JLabel("Current doctor: " + r.getDoctor().getName() + " " + r.getDoctor().getSurname()));
                    JButton remove = new JButton("Free room");
                    remove.addActionListener(a -> {
                        controller.endOperation(r);
                        this.refreshOpRooms();
                    });
                    center.add(remove);
                    JButton info = new JButton("View patient's info");
                    info.addActionListener(a -> {
                        new PatientInfo(r.getPatient(), false);
                    });
                } else {
                    center.add(new JLabel("Available for use"));
                }
                center.add(new JSeparator(SwingConstants.HORIZONTAL));
            });
            center.revalidate();
        } catch (IllegalStateException e) {
            center.removeAll();
            center.repaint();
            center.add(new JLabel(e.getMessage()));
            center.revalidate();
        }
    }
    /**
     * Public method to refresh operating rooms list.
     */
    public static void refreshOperatingRooms() {
        opRooms.doClick();
    }
    /**
     *
     * @param name        name.
     * @param surname     surname.
     * @param codFis      fiscal number.
     * @param sex         sex.
     * @param disease     disease.
     * @param age         age.
     * @param priority    priorità.
     * @throws IllegalStateException      if patient already exists.
     * @throws IllegalArgumentException   if arguments are invalid.
     */
    public static void createPatient(final String name, final String surname, final String codFis, final String sex,
                                     final String disease, final int age, final String priority) throws IllegalStateException, IllegalArgumentException {
        controller.createPatient(name, surname, codFis, sex, disease, age, priority);
    }
    /**.
     * 
     * @param patient   the patient to dismiss.
     * @throws IllegalStateException    exception is thrown if patient is being operated, meaning he can't be removed.
     */
    public static void dismissPatient(final Patient patient) throws IllegalStateException {
        controller.dismissPatient(patient);
    }
    /**
     * 
     * @param name nome.
     * @param surname cognome.
     * @param codFis codice fiscale.
     * @param sex sesso.
     * @param age età.
     * @param specialization specializzazione.
     * @throws IllegalStateException exception.
     */
    public static void createDoctor(final String name, final String surname, final String codFis, final String sex,
                                    final int age, final String specialization) throws IllegalStateException {
        controller.createDoctor(name, surname, codFis, age, sex, specialization);
    }
    /**
     * 
     * @param doctor doctor.
     * @throws IllegalStateException exception.
     */
    public static void fireDoctor(final Doctor doctor) throws IllegalStateException {
        controller.fireDoctor(doctor);
    }

    /**
     * 
     * @return doctors.
     * @throws IllegalStateException exceltion.
     */
    public static List<Doctor> getDoctors() throws IllegalStateException {
        return controller.getDoctors();
    }
    /**
     * 
     * @return wards.
     * @throws IllegalStateException exception
     */
    public static List<Ward> getWards() throws IllegalStateException {
        return controller.getWards();
    }
    /**
     * 
     * @return returns a list of all operating rooms.
     * @throws IllegalStateException exception if no operatong rooms are present.
     */
    public static List<OperatingRoom> getOperatingRooms() {
        return controller.getOperatingRooms();
    }
    /**
     * 
     * @return returns a list of all free operating rooms.
     * @throws IllegalStateException exception if no operatong rooms are present.
     */
    public static List<OperatingRoom> getFreeOperatingRooms() {
        return controller.getfreeOperatingRooms();
    }
    /**
     * 
     * @param patient   patient who starts surgery.
     * @param room      romm in which he's being operatoed
     */
    public static void startOperation(final Patient patient, final OperatingRoom room) {
        controller.startOperation(patient, room);
    }
    /**
     * @param patient
     *    the Patient to assign
     * @param doctor
     *    the Doctor to whom the Patient is assigned
     * @param ward
     *    the Ward in which the Patient will be placed
     * @throws IllegalStateException e
     */
    public static void assignPatient(final Patient patient, final Doctor doctor, final Ward ward) throws IllegalStateException {
        controller.assignPatient(patient, doctor, ward);
    }
}

