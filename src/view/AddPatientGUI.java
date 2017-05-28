package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import util.Enums;

/**
 * GUI opens window to add a patient.
 *
 */
public class AddPatientGUI extends JFrame {

    /**
     * 
     */
    private static final long serialVersionUID = -6704660468332147609L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private final int textSize = 25;
    private final Float font = 20.0f;

    private String name, surname, codFis, sex, disease, priority;
    private int age;
    /**
     * 
     */
    public AddPatientGUI() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        frame.setSize(width / 3, height / 3);
        frame.setLocationByPlatform(true);
        frame.setLayout(new BorderLayout());
        frame.setTitle("Insert patient info");
        frame.setMinimumSize(frame.getSize());

        //Panels
        JPanel canvas = new JPanel();
        frame.add(canvas, BorderLayout.WEST);
        canvas.setLayout(new BoxLayout(canvas, BoxLayout.PAGE_AXIS));
        JPanel canvas2 = new JPanel();
        frame.add(canvas2,  BorderLayout.CENTER);
        canvas2.setLayout(new BoxLayout(canvas2, BoxLayout.PAGE_AXIS));
        JPanel canvas3 = new JPanel();
        frame.add(canvas3,  BorderLayout.EAST);
        canvas3.setLayout(new FlowLayout());

        //Labels and textfields
        JLabel labelName = new JLabel("Name: ");
        labelName.setFont(labelName.getFont().deriveFont(font));
        labelName.setAlignmentX(Component.RIGHT_ALIGNMENT);
        JTextField textName = new JTextField();
        textName.setColumns(textSize);

        JLabel labelSurname = new JLabel("Surname: ");
        labelSurname.setFont(labelSurname.getFont().deriveFont(font));
        labelSurname.setAlignmentX(Component.RIGHT_ALIGNMENT);
        JTextField textSurname = new JTextField();

        JLabel labelCodFis = new JLabel("CodFis: ");
        labelCodFis.setFont(labelCodFis.getFont().deriveFont(font));
        labelCodFis.setAlignmentX(Component.RIGHT_ALIGNMENT);
        JTextField textCodFis = new JTextField();

        JLabel labelAge = new JLabel("Age: ");
        labelAge.setFont(labelAge.getFont().deriveFont(font));
        labelAge.setAlignmentX(Component.RIGHT_ALIGNMENT);
        JTextField textAge = new JTextField();

        JLabel labelSex = new JLabel("Sex: ");
        labelSex.setFont(labelSex.getFont().deriveFont(font));
        labelSex.setAlignmentX(Component.RIGHT_ALIGNMENT);
        JComboBox<String> textSex = new JComboBox<String>(Enums.Sexes.getSexNames());

        JLabel labelDisease = new JLabel("Disease: ");
        labelDisease.setFont(labelDisease.getFont().deriveFont(font));
        labelDisease.setAlignmentX(Component.RIGHT_ALIGNMENT);
        JTextField textDisease = new JTextField();

        JLabel labelPriority = new JLabel("Priority: ");
        labelPriority.setFont(labelPriority.getFont().deriveFont(font));
        labelPriority.setAlignmentX(Component.RIGHT_ALIGNMENT);
        JComboBox<String> textPriority = new JComboBox<String>(Enums.Priorities.getPrioNames());

        //confirm button
        JButton confirm = new JButton("Confirm");
        confirm.addActionListener(a -> {
            try {
                name = textName.getText();
                surname = textSurname.getText();
                codFis = textCodFis.getText();
                sex = textSex.getSelectedItem().toString();
                disease = textDisease.getText();
                age = Integer.parseInt(textAge.getText());
                priority = textPriority.getSelectedItem().toString();
                GUI.createPatient(name, surname, codFis, sex, disease, age, priority);
                JOptionPane.showMessageDialog(frame, "Patient added correctly");
                frame.dispose();
                GUI.refreshWaiting();
            } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(frame, "Invalid age");
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(frame, e.getMessage());
            } catch (IllegalStateException e) {
                JOptionPane.showMessageDialog(frame, e.getMessage());
            }
        });

        //adding componets to respective panels
        canvas.add(labelName);
        canvas2.add(textName);
        canvas.add(labelSurname);
        canvas2.add(textSurname);
        canvas.add(labelCodFis);
        canvas2.add(textCodFis);
        canvas.add(labelAge);
        canvas2.add(textAge);
        canvas.add(labelSex);
        canvas2.add(textSex);
        canvas.add(labelDisease);
        canvas2.add(textDisease);
        canvas.add(labelPriority);
        canvas2.add(textPriority);
        canvas3.add(confirm);

        frame.setVisible(true);
        frame.pack();
    }
}
