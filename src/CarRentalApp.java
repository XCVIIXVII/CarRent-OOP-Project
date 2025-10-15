// Main Class: Demonstrates GUI interaction with Car object, selection structures, loops, and getter/setter usage

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CarRentalApp {

    public static void main(String[] args) {
        // Create car object using parameterized constructor
        Car myCar = new Car("Toyota", "Vios", "ABC1234", 2020, 150.0, true, 50000);

        // Create JFrame window
        JFrame frame = new JFrame("Car Rental System");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // Display car details
        JTextArea carDetails = new JTextArea(8, 30);
        carDetails.setEditable(false);
        carDetails.setText(myCar.getCarDetails());

        // Input for rental days
        JLabel daysLabel = new JLabel("Enter number of rental days:");
        JTextField daysField = new JTextField(10);

        // Buttons
        JButton rentButton = new JButton("Rent Car");
        JButton toggleButton = new JButton("Toggle Availability");
        JButton mileageButton = new JButton("Add 1000 KM");
        JButton refreshButton = new JButton("Refresh Details");

        // Label to display total cost
        JLabel costLabel = new JLabel("Total Cost: RM 0.00");

        // Rent Car button action
        rentButton.addActionListener(e -> {
            if (myCar.isAvailable()) {
                try {
                    int days = Integer.parseInt(daysField.getText());
                    double cost = myCar.calculateRentalCost(days);
                    myCar.toggleAvailability(); // Update availability
                    costLabel.setText("Total Cost: RM " + cost);
                    carDetails.setText(myCar.getCarDetails());
                    JOptionPane.showMessageDialog(frame, "Car rented successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid number of days.");
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Car is not available.");
            }
        });

        // Toggle availability button action
        toggleButton.addActionListener(e -> {
            myCar.toggleAvailability();
            carDetails.setText(myCar.getCarDetails());
        });

        // Update mileage button action (loop example: 3 trips)
        mileageButton.addActionListener(e -> {
            for (int i = 0; i < 3; i++) {
                myCar.setMileage(myCar.getMileage() + 1000);
            }
            carDetails.setText(myCar.getCarDetails());
            JOptionPane.showMessageDialog(frame, "Mileage updated after 3 trips!");
        });

        // Refresh details button
        refreshButton.addActionListener(e -> carDetails.setText(myCar.getCarDetails()));

        // Add components to frame
        frame.add(carDetails);
        frame.add(daysLabel);
        frame.add(daysField);
        frame.add(rentButton);
        frame.add(toggleButton);
        frame.add(mileageButton);
        frame.add(refreshButton);
        frame.add(costLabel);

        // Make window visible
        frame.setVisible(true);
    }
}
