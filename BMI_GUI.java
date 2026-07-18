// Name: [Your Name Here]
// Student Number: [Your Student Number Here]

import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.time.LocalDate;
import javax.swing.*;

public class BMI_GUI extends JFrame implements ActionListener {

    // --- GUI Components ---

    // 2.7: Menu system components
    private JMenuBar menuBar = new JMenuBar();
    private JMenu fileMenu = new JMenu("File");
    private JMenu helpMenu = new JMenu("Help");
    private JMenuItem exitMenuItem = new JMenuItem("Exit");
    private JMenuItem aboutMenuItem = new JMenuItem("About");

    // 2.2: Appropriate labels and text fields
    private JLabel nameLabel = new JLabel("Name:");
    private JTextField nameTextField = new JTextField(15);

    private JLabel weightLabel = new JLabel("Weight (kg):");
    private JTextField weightTextField = new JTextField(15);

    private JLabel heightLabel = new JLabel("Height (meters):");
    private JTextField heightTextField = new JTextField(15);

    // 2.2: Calculate, Clear, and Save buttons
    private JButton bmiButton = new JButton("Calculate BMI");
    private JButton clearButton = new JButton("Clear All");
    private JButton saveButton = new JButton("Save"); // 2.8 requirement

    // 2.2: A non-editable text field to display the calculated BMI value
    private JTextField bmiTextField = new JTextField("Enter your details.", 25);

    /**
     * Constructor sets up the GUI and Layout
     */
    public BMI_GUI() {
        // --- Setup Menu ---
        fileMenu.add(exitMenuItem);
        helpMenu.add(aboutMenuItem);
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        // Add action listeners to menu items
        exitMenuItem.addActionListener(this);
        aboutMenuItem.addActionListener(this);

        // --- Setup Layouts (2.9: Use of Layout Managers) ---
        // Input panel using GridLayout to arrange labels and text fields neatly
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.add(nameLabel);
        inputPanel.add(nameTextField);
        inputPanel.add(weightLabel);
        inputPanel.add(weightTextField);
        inputPanel.add(heightLabel);
        inputPanel.add(heightTextField);

        // Button panel using FlowLayout
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(bmiButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(saveButton);

        // Result panel
        JPanel resultPanel = new JPanel(new FlowLayout());
        resultPanel.add(new JLabel("Calculated Result:"));
        resultPanel.add(bmiTextField);
        bmiTextField.setEditable(false); // Make it non-editable

        // Setup the Main Frame Layout (BorderLayout)
        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);

        // Register Action Listeners for buttons
        bmiButton.addActionListener(this);
        clearButton.addActionListener(this);
        saveButton.addActionListener(this);
    }

    /**
     * Handles all button and menu clicks
     */
    public void actionPerformed(ActionEvent e) {
        String clickedButton = e.getActionCommand();

        if (clickedButton.equals("Calculate BMI")) {
            handleCalculate();
        } else if (clickedButton.equals("Clear All")) {
            handleClear();
        } else if (clickedButton.equals("Save")) {
            handleSave();
        } else if (clickedButton.equals("Exit")) {
            System.exit(0); // Closes the application
        } else if (clickedButton.equals("About")) {
            JOptionPane.showMessageDialog(this, 
                "BMI Calculator Application\nCreated for Java Skills Assessment.", 
                "About", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Logic for the Calculate BMI action
     */
    private void handleCalculate() {
        String nameInput = nameTextField.getText().trim();
        String weightInput = weightTextField.getText().trim();
        String heightInput = heightTextField.getText().trim();

        // Validation for empty fields
        if (nameInput.isEmpty() || weightInput.isEmpty() || heightInput.isEmpty()) {
            bmiTextField.setText("Please fill all details!");
            return;
        }

        double weight = 0;
        double height = 0;

        try {
            weight = Double.parseDouble(weightInput);
            height = Double.parseDouble(heightInput);
        } catch (NumberFormatException except) {
            bmiTextField.setText("Height/Weight must be numeric!");
            return;
        }

        // 2.5: Once created, all data must come from the BMI object
        BMI myBMI = new BMI(nameInput, height, weight);
        
        // 2.3: Calculate BMI in the object
        float calculatedBMI = myBMI.calculateBMI();
        String category = determineCategory(calculatedBMI);

        // Update the non-editable result text field
        bmiTextField.setText(String.format("BMI is %.1f (%s)", calculatedBMI, category));

        // 2.4: Pop-up message box with name, BMI, and category
        String message = String.format("Hello %s!\nYour BMI is %.1f.\nYou are considered %s.", 
                                       myBMI.getName(), calculatedBMI, category);
        JOptionPane.showMessageDialog(this, message, "BMI Result", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Logic to determine BMI category
     */
    private String determineCategory(float bmi) {
        if (bmi < 18.5f) {
            return "Underweight";
        } else if (bmi >= 18.5f && bmi <= 25.0f) {
            return "Normal";
        } else {
            return "Overweight";
        }
    }

    /**
     * Logic for the Clear All button action
     */
    private void handleClear() {
        nameTextField.setText("");
        weightTextField.setText("");
        heightTextField.setText("");
        bmiTextField.setText("Enter your details.");
    }

    /**
     * Logic for the Save button action
     */
    private void handleSave() {
        String currentResult = bmiTextField.getText();
        
        // Ensure a calculation has been made before saving
        if (currentResult.startsWith("Enter") || currentResult.startsWith("Please") || currentResult.contains("must be numeric")) {
            JOptionPane.showMessageDialog(this, "Please calculate a valid BMI first.", "Cannot Save", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2.8: Write date, name, and BMI to myBMI.txt
        try (PrintWriter writer = new PrintWriter(new FileWriter("myBMI.txt", true))) {
            LocalDate today = LocalDate.now();
            String name = nameTextField.getText().trim();
            writer.println(today.toString() + "," + name + "," + currentResult);
            JOptionPane.showMessageDialog(this, "Record saved to myBMI.txt successfully!", "Save Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "File error: Could not save the data.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Main entry point
    public static void main(String[] args) {
        BMI_GUI myFrame = new BMI_GUI();
        myFrame.setTitle("BMI Calculator");
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myFrame.setSize(450, 250);
        myFrame.setLocationRelativeTo(null); // Centers window on screen
        myFrame.setVisible(true);
    }
}
