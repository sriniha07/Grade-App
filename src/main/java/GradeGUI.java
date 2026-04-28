import javax.swing.*;
import java.awt.event.*;

public class GradeGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Grade Calculator");

        JTextField m1 = new JTextField();
        JTextField m2 = new JTextField();
        JTextField m3 = new JTextField();

        JButton btn = new JButton("Calculate");
        JLabel result = new JLabel("");

        m1.setBounds(50, 50, 100, 30);
        m2.setBounds(50, 100, 100, 30);
        m3.setBounds(50, 150, 100, 30);

        btn.setBounds(50, 200, 100, 30);
        result.setBounds(50, 250, 200, 30);

        frame.add(m1);
        frame.add(m2);
        frame.add(m3);
        frame.add(btn);
        frame.add(result);

        frame.setSize(300, 350);
        frame.setLayout(null);
        frame.setVisible(true);

        GradeCalculator gc = new GradeCalculator();

        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int a = Integer.parseInt(m1.getText());
                int b = Integer.parseInt(m2.getText());
                int c = Integer.parseInt(m3.getText());

                String grade = gc.calculateGrade(a, b, c);
                result.setText("Grade: " + grade);
            }
        });
    }
}