package View;

import Controller.controller;
import java.awt.*;
import javax.swing.*;

public class FoodView extends JFrame {
    private JTextField txtId = new JTextField(10);
    private JTextArea resultArea = new JTextArea(20,30);

    public FoodView(controller controller) {
        setTitle("Food Quality Checker");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton checkBtn = new JButton("Check");
        JButton reportBtn = new JButton("Report");

        add(new JLabel("Enter Food ID:"));
        add(txtId);
        add(checkBtn);
        add(reportBtn);
        add(new JScrollPane(resultArea));

        checkBtn.addActionListener(e -> {
            String id = txtId.getText().trim();
            
            resultArea.append(controller.checkFood(id) + "\n");
        });

        reportBtn.addActionListener(e -> {
            resultArea.append(controller.getReport() + "\n");
        });

        pack();
        setVisible(true);
    }
}

