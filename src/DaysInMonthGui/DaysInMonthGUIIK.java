package DaysInMonthGui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DaysInMonthGUIIK {
    private JPanel rootPanel;
    private JPanel inputPanel;
    private JPanel resultPanel;
    private JTextField resultTextField;
    private JLabel enterMonthLabel;
    private JTextField monthTextField;
    private JButton calculateButton;

    public DaysInMonthGUIIK() {
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int month = 8;
                String monthString;
                try {
                    month = Integer.parseInt(monthTextField.getText());
                }
                catch (NumberFormatException ex) {JOptionPane.showMessageDialog(null,"Please enter a number","Error",JOptionPane.ERROR_MESSAGE);}

                switch (month) {
                    case 1: monthString = "January";
                        resultTextField.setText(monthString + ": " + " 31");
                        break;
                    case 2: monthString =
                            "February";
                        resultTextField.setText(monthString + ": " + " 28");
                        break;
                    case 3: monthString = "March";
                        resultTextField.setText(monthString + ": " + " 31");
                        break;
                    case 4: monthString = "April";
                        resultTextField.setText(monthString + ": " + " 30");
                        break;
                    case 5: monthString = "May";
                        resultTextField.setText(monthString + ": " + " 31");
                        break;
                    case 6: monthString = "June";
                        resultTextField.setText(monthString + ": " + " 30");
                        break;

                    case 7: monthString = "July";
                        resultTextField.setText(monthString + ": " + " 31");
                        break;
                    case 8: monthString = "August";
                        resultTextField.setText(monthString + ": " + " 31");
                        break;
                    case 9: monthString = "September";
                        resultTextField.setText(monthString + ": " + " 30");
                        break;
                    case 10: monthString = "October";
                        resultTextField.setText(monthString + ": " + " 31");
                        break;
                    case 11: monthString = "November";
                        resultTextField.setText(monthString + ": " + " 30");
                        break;
                    case 12: monthString = "December";
                        resultTextField.setText(monthString + ": " + " 31");
                        break;
                    default: monthString = "Invalid month";
                        resultTextField.setText(monthString);
                        break;


                }

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("DaysInMonthGUIIK");
        frame.setContentPane(new DaysInMonthGUIIK().rootPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);

    }
}
