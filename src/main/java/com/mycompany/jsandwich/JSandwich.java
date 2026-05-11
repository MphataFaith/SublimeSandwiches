/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jsandwich;

/**
 *
 * @author 25041208
 */
// JSandwich.java
// Sublime Sandwich Shop Application

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JSandwich extends JFrame implements ActionListener
{
    // Sandwich options
    String[] sandwiches = {"Chicken - R45", "Beef - R55", "Veggie - R35"};
    double[] sandwichPrices = {45.0, 55.0, 35.0};

    // Bread options
    String[] breads = {"White Bread", "Brown Bread", "Rye Bread"};
    double[] breadPrices = {5.0, 7.0, 10.0};

    // GUI Components
    JComboBox<String> sandwichBox;
    JComboBox<String> breadBox;
    JLabel totalLabel;

    public JSandwich()
    {
        // Frame settings
        setTitle("Sublime Sandwich Shop");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Heading
        JLabel heading = new JLabel("Welcome to Sublime Sandwich Shop");
        heading.setFont(new Font("Arial", Font.BOLD, 16));

        // Sandwich selection
        JLabel sandwichLabel = new JLabel("Choose Sandwich:");
        sandwichBox = new JComboBox<>(sandwiches);

        // Bread selection
        JLabel breadLabel = new JLabel("Choose Bread:");
        breadBox = new JComboBox<>(breads);

        // Button
        JButton calculateButton = new JButton("Calculate Price");
        calculateButton.addActionListener(this);

        // Total label
        totalLabel = new JLabel("Total Price: R0.00");

        // Add components
        add(heading);
        add(sandwichLabel);
        add(sandwichBox);
        add(breadLabel);
        add(breadBox);
        add(calculateButton);
        add(totalLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        int sandwichChoice = sandwichBox.getSelectedIndex();
        int breadChoice = breadBox.getSelectedIndex();

        double total =
                sandwichPrices[sandwichChoice] +
                breadPrices[breadChoice];

        totalLabel.setText("Total Price: R" + total);
    }

    public static void main(String[] args)
    {
        new JSandwich();
    }
}
