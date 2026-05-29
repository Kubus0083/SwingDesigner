package org.example;
import javax.swing.*;
import java.awt.Color;

public class BmiCalculator extends JFrame {
    private JPanel mainPanel;
    private JTextField weightField;
    private JTextField heightField;
    private JButton calculateButton;
    private JLabel resultLabel;

    public BmiCalculator() {
        setContentPane(mainPanel);
        setTitle("Kalkulator BMI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setVisible(true);
        calculateButton.addActionListener(e -> calculateBmi());
    }

    private void calculateBmi() {
        try {
            String weightText = weightField.getText().replace(",", ".");
            String heightText = heightField.getText().replace(",", ".");

            double weight = Double.parseDouble(weightText);
            double heightCm = Double.parseDouble(heightText);

            if (weight <= 0 || heightCm <= 0) {
                resultLabel.setForeground(Color.RED);
                resultLabel.setText("Błąd: Wartości muszą być większe od 0!");
                return;
            }
            double heightM = heightCm / 100.0;
            double bmi = weight / (heightM * heightM);

            resultLabel.setForeground(Color.BLACK);
            resultLabel.setText(String.format("Twoje BMI wynosi: %.2f", bmi));

        } catch (NumberFormatException ex) {
            resultLabel.setForeground(Color.RED);
            resultLabel.setText("Błąd: Wprowadź poprawne wartości liczbowe!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BmiCalculator());
    }
}