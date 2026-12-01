
/* CSCI-185 -- Computer Programming 2
Fall 2026
Lab M7 2: Advanced Java GUI Lab
Student: Hyrum Ayao, Jaiden Plaza, Nicholas Tanking
Professor: Dr. Wenjia Li
Date: 01 Dec 2026
Iteration 1.5
 */
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class MeasurementConvertor extends JFrame implements ActionListener {
    public MeasurementConvertor(){
        this.setLayout(new GridLayout(3, 2, 5, 5));
        this.add(new JLabel("Pounds(lbs)"));
        this.add(new JTextField(5));
        this.add(new JLabel("Kilograms(kg)"));
        this.add(new JTextField(5));
        this.add(new JButton("Convert"));
        this.add(new JButton("Clear"));
    }

    public static void main(String[] args){
        MeasurementConvertor frame = new MeasurementConvertor();
        frame.setTitle("Measurement Convertor");
        frame.setSize(300, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(3);
        frame.setVisible(true);
    }





    public void actionPerformed(ActionEvent e) {

    }
}
