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
import javax.swing.JTextArea;
import javax.swing.JTextField;

import model.Enums;

/**
 * 
 *
 */
public class AddDoctorGUI extends JFrame implements ActionListener {

    private static final long serialVersionUID = 2111765077594313816L;
    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();
    private final int textSize = 25;
    private final Float font = 20.0f;

    private JTextField textName, textSurname, textCodFis, textAge;
    private JComboBox<String> textSex;
    private JComboBox<String> textSpecialization;
    private JButton confirm;
    private JTextArea message;
    private String name, surname, codFis, sex, specialization;
    private int age;
    private final int columns = 30, rows = 3;

    /**
     * Constructor for addPatient.
     */
    public AddDoctorGUI() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        frame.setSize(width / 3, height / 3);
        frame.setLocationByPlatform(true);
        frame.setLayout(new BorderLayout());
        frame.setTitle("Insert doctor info");

        JLabel labelName = new JLabel("Name: ");
        labelName.setFont(labelName.getFont().deriveFont(font));
        labelName.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textName = new JTextField();
        textName.setColumns(textSize);

        JLabel labelSurname = new JLabel("Surname: ");
        labelSurname.setFont(labelSurname.getFont().deriveFont(font));
        labelSurname.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textSurname = new JTextField();

        JLabel labelCodFis = new JLabel("CodFis: ");
        labelCodFis.setFont(labelCodFis.getFont().deriveFont(font));
        labelCodFis.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textCodFis = new JTextField();

        JLabel labelAge = new JLabel("Age: ");
        labelAge.setFont(labelAge.getFont().deriveFont(font));
        labelAge.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textAge = new JTextField();

        JLabel labelSex = new JLabel("Sex: ");
        labelSex.setFont(labelSex.getFont().deriveFont(font));
        labelSex.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textSex = new JComboBox<String>(Enums.Sexes.getSexNames());

        JLabel labelSpecialization = new JLabel("Specialization: ");
        labelSpecialization.setFont(labelSpecialization.getFont().deriveFont(font));
        labelSpecialization.setAlignmentX(Component.RIGHT_ALIGNMENT);
        textSpecialization = new JComboBox<String>(Enums.Specializations.getSpecNames());

        confirm = new JButton("Confirm");
        confirm.addActionListener(this);
        message = new JTextArea();
        message.setEditable(false);
        message.setSize(columns, rows);

        JPanel canvas = new JPanel();
        frame.add(canvas, BorderLayout.WEST);
        canvas.setLayout(new BoxLayout(canvas, BoxLayout.PAGE_AXIS));
        JPanel canvas2 = new JPanel();
        frame.add(canvas2, BorderLayout.CENTER);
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
        canvas.add(labelSpecialization);
        canvas2.add(textSpecialization);
        canvas3.add(confirm);
        canvas3.add(message);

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
            specialization = textSpecialization.getSelectedItem().toString();
            age = Integer.parseInt(textAge.getText());
            GUI.createDoctor(name, surname, codFis, sex, age, specialization);
        }
    }

}
