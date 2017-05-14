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

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;

import controller.ControllerImpl;

/**
 * 
 *
 */
public class GUI extends JFrame implements ActionListener {


    private static final long serialVersionUID = 1L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private JButton addPatient, addDoctor, load, save;
    private JLabel center;
    private JScrollPane scroll;
    private final int gridHeight = 5;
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

        addPatient = new JButton("Add patient");
        addPatient.addActionListener(this);
        addDoctor = new JButton("Add doctor");
        addDoctor.addActionListener(this);
        JSeparator separator = new JSeparator();
        load = new JButton("Load");
        load.addActionListener(this);
        save = new JButton("Save");
        save.addActionListener(this);

        JPanel box = new JPanel(new GridLayout(gridHeight, gridWidth));
        box.add(load);
        box.add(save);
        box.add(separator);
        box.add(addPatient);
        box.add(addDoctor);
        JPanel west = new JPanel(new GridBagLayout());
        west.add(box);

        center = new JLabel("Scrollable label");
        scroll = new JScrollPane(center);
        frame.add(west, BorderLayout.WEST);
        frame.add(scroll);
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


}

