/* CSCI-185 -- Computer Programming 2
Fall 2026
Lab M7 2: Advanced Java GUI Lab
Student: Hyrum Ayao, Jaiden Plaza, Nicholas Tanking
Professor: Dr. Wenjia Li
Date: INSERT DATE
Iteration 1.2

// 1.6 update note: should we replace message dialogue with error message throws?

 */

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class MeasurementConvertor extends JFrame implements ActionListener {

    // declaring components to use them
    private JTextField poundField;
    private JTextField kilogramField;
    private JButton convertButton;
    private JButton clearButton;

    // GUI constructor
    public MeasurementConvertor(){
        this.setLayout(new GridLayout(3, 2, 5, 5));

        poundField = new JTextField(5);
        kilogramField = new JTextField(5);
        // can set/lock edit using .setEditable(false)

        convertButton = new JButton("Convert");
        clearButton = new JButton("Clear");

        this.add(new JLabel("Pounds(lbs)"));
        this.add(poundField);
        this.add(new JLabel("Kilograms(kg)"));
        this.add(kilogramField);
        this.add(convertButton);
        this.add(clearButton);

        //actionlisteneres for reacting to things
        convertButton.addActionListener(this);
        clearButton.addActionListener(this);
    }

    public static void main(String[] args){
        MeasurementConvertor frame = new MeasurementConvertor();
        frame.setTitle("Measurement Convertor");
        frame.setSize(300, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        //exceptions
        // check for input, do if int/double, else if letters or negative, then exception
        // if both fields non-null, then throw exception
        // check for both null, then exception

        // Convert Button 
        if (e.getSource() == convertButton){
            // by default set both fields to editable
            poundField.setEditable(true);
            kilogramField.setEditable(true);

            try {
                // empty check
                if (poundField.getText().trim().isEmpty() && kilogramField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Field is empty");
                } else if // both fields have input check
                    (!poundField.getText().trim().isEmpty() && !kilogramField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Input only allowed in one field");

                // --lb to kg--
                } else if (!poundField.getText().trim().isEmpty()){ 
                    double pounds = Double.parseDouble(poundField.getText());

                    // negative pounds check
                    if (pounds < 0){
                        JOptionPane.showMessageDialog(this, "Please enter non-negative number");
                    } else {
                        double kgResult = pounds * 0.45359237;
                        // double to string conversion
                        kilogramField.setText(String.valueOf(kgResult));
                    }

                // --kg to lb--
                } else {
                    double kilograms = Double.parseDouble(kilogramField.getText());

                    if (kilograms < 0) {
                        JOptionPane.showMessageDialog(this, "Please enter non-negative number");
                    } else {
                        double pounds = kilograms / 0.45359237;
                        poundField.setText(String.valueOf(pounds));
                    }
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid number");
            }
        } 

        // Clear Button
        if (e.getSource() == clearButton){
            // clear fields back to ""
            poundField.setText("");
            kilogramField.setText("");
        }
    }
}
