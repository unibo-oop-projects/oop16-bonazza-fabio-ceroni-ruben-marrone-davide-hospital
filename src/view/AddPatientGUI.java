package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.Enums;

/**
 * GUI opens window to add a patient.
 *
 */
public class AddPatientGUI extends JFrame implements ActionListener {

    private static final long serialVersionUID = -1950120880146044222L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private final int textSize = 25;
    private final Float font = 20.0f;

    private JLabel labelName, labelSurname, labelCodFis, labelAge, labelSex, labelDisease, labelPriority;
    private JTextField textName, textSurname, textCodFis, textAge, textDisease;
    private JComboBox<Enums.Sexes> textSex;
    private JComboBox<Enums.Priorities> textPriority;
    private JButton confirm;

    private String name, surname, codFis, sex, disease;
    private int age, priority;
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

        labelName = new JLabel("Name: ");
        labelName.setFont(labelName.getFont().deriveFont(font));
        labelName.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textName = new JTextField();
        textName.setColumns(textSize);

        labelSurname = new JLabel("Surname: ");
        labelSurname.setFont(labelSurname.getFont().deriveFont(font));
        labelSurname.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textSurname = new JTextField();

        labelCodFis = new JLabel("CodFis: ");
        labelCodFis.setFont(labelCodFis.getFont().deriveFont(font));
        labelCodFis.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textCodFis = new JTextField();

        labelAge = new JLabel("Age: ");
        labelAge.setFont(labelAge.getFont().deriveFont(font));
        labelAge.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textAge = new JTextField();

        labelSex = new JLabel("Sex: ");
        labelSex.setFont(labelSex.getFont().deriveFont(font));
        labelSex.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textSex = new JComboBox<Enums.Sexes>(Enums.Sexes.values());

        labelDisease = new JLabel("Disease: ");
        labelDisease.setFont(labelDisease.getFont().deriveFont(font));
        labelDisease.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textDisease = new JTextField();

        labelPriority = new JLabel("Priority: ");
        labelPriority.setFont(labelPriority.getFont().deriveFont(font));
        labelPriority.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textPriority = new JComboBox<Enums.Priorities>(Enums.Priorities.values());

        confirm = new JButton("Confirm");
        confirm.addActionListener(this);

        JPanel canvas = new JPanel();
        frame.add(canvas, BorderLayout.WEST);
        canvas.setLayout(new BoxLayout(canvas, BoxLayout.PAGE_AXIS));
        JPanel canvas2 = new JPanel();
        frame.add(canvas2,  BorderLayout.CENTER);
        canvas2.setLayout(new BoxLayout(canvas2, BoxLayout.PAGE_AXIS));
        JPanel canvas3 = new JPanel();
        frame.add(canvas3,  BorderLayout.EAST);
        canvas3.setLayout(new FlowLayout());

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

    @Override
    public void actionPerformed(final ActionEvent event) {
        if (event.getSource() == confirm) {
            name = textName.getText();
            surname = textSurname.getText();
            codFis = textCodFis.getText();
            sex = textSex.getSelectedItem().toString();
            disease = textDisease.getText();
            age = Integer.parseInt(textAge.getText());
            priority = Integer.parseInt(textPriority.getSelectedItem().toString());
            GUI.createPatient(name, surname, codFis, sex, disease, age, priority);
        }
    }
}
