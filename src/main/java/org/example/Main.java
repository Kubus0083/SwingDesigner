package org.example;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            SimpleTest simpleWindow = new SimpleTest();

            BmiCalculator bmiWindow = new BmiCalculator();


        });
    }
}