package exception;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Myalculator extends JFrame {

    JTextField num1Field, num2Field;
    JLabel resultSub, resultAdd, resultMul, resultDiv;

   
    public Myalculator() {

        setTitle("My Calculator");
        setSize(500, 250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Number 1:");
        l1.setBounds(20, 20, 100, 30);
        add(l1);

        num1Field = new JTextField();
        num1Field.setBounds(120, 20, 100, 30);
        add(num1Field);

        JLabel l2 = new JLabel("Number 2:");
        l2.setBounds(20, 60, 100, 30);
        add(l2);

        num2Field = new JTextField();
        num2Field.setBounds(120, 60, 100, 30);
        add(num2Field);

        JButton btnSub = new JButton("Subtract");
        btnSub.setBounds(20, 110, 100, 30);
        add(btnSub);

        JButton btnAdd = new JButton("ADD");
        btnAdd.setBounds(130, 110, 100, 30);
        add(btnAdd);

        JButton btnMul = new JButton("Multiply");
        btnMul.setBounds(240, 110, 100, 30);
        add(btnMul);

        JButton btnDiv = new JButton("Divide");
        btnDiv.setBounds(350, 110, 100, 30);
        add(btnDiv);

        resultSub = new JLabel("Result: ");
        resultSub.setBounds(20, 150, 150, 30);
        add(resultSub);

        resultAdd = new JLabel("Result: ");
        resultAdd.setBounds(130, 150, 150, 30);
        add(resultAdd);

        resultMul = new JLabel("Result: ");
        resultMul.setBounds(240, 150, 150, 30);
        add(resultMul);

        resultDiv = new JLabel("Result: ");
        resultDiv.setBounds(350, 150, 150, 30);
        add(resultDiv);

        // Action listeners
        btnSub.addActionListener(e -> calculate("sub"));
        btnAdd.addActionListener(e -> calculate("add"));
        btnMul.addActionListener(e -> calculate("mul"));
        btnDiv.addActionListener(e -> calculate ("Div"));

        setVisible(true);
    }

    private void calculate(String type) {
        try {
            int n1 = Integer.parseInt(num1Field.getText());
            int n2 = Integer.parseInt(num2Field.getText());

            switch (type) {
                case "sub":
                    resultSub.setText("Result: " + (n1 - n2));
                    break;
                case "add":
                    resultAdd.setText("Result: " + (n1 + n2));
                    break;
                case "mul":
                    resultMul.setText("Result: " + (n1 * n2));
                    break;
                case "div":
                    if (n2 == 0)
                        resultDiv.setText("Result: Cannot divide");
                    else
                        resultDiv.setText("Result: " + (n1 / n2));
                    break;
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    // MAIN method to run program
    public static void main(String[] args) {
        new Myalculator();
    }
}
