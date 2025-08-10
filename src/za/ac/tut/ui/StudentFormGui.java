/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author pertu
 */
public class StudentFormGui extends JFrame {

    private javax.swing.JPanel actionPanel;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton clearbutton;
    private javax.swing.JLabel genderLabel;
    private javax.swing.JPanel genderPanel;
    private javax.swing.JComboBox<String> genderSelect;
    private javax.swing.JLabel infoLabel;
    private javax.swing.JPanel infoPanel;
    private javax.swing.JTextArea infoTextFill;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel labelPanel;
    private javax.swing.JTextField studentNameFill;
    private javax.swing.JLabel studentNameLabel;
    private javax.swing.JPanel studentNamePanel;
    private javax.swing.JTextField studentNumberFill;
    private javax.swing.JLabel studentNumberLabel;
    private javax.swing.JPanel studentNumberPanel;
    private javax.swing.JButton submitButton;
    private javax.swing.JLabel titleOfForm;

    public StudentFormGui() {
        clearbutton = new javax.swing.JButton();
        labelPanel = new javax.swing.JPanel();
        titleOfForm = new javax.swing.JLabel();
        studentNumberPanel = new javax.swing.JPanel();
        studentNumberLabel = new javax.swing.JLabel();
        studentNumberFill = new javax.swing.JTextField(10);
        studentNamePanel = new javax.swing.JPanel();
        studentNameLabel = new javax.swing.JLabel();
        studentNameFill = new javax.swing.JTextField(10);
        genderPanel = new javax.swing.JPanel();
        genderLabel = new javax.swing.JLabel();
        genderSelect = new javax.swing.JComboBox<>();
        infoPanel = new javax.swing.JPanel();
        infoLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        infoTextFill = new javax.swing.JTextArea();
        actionPanel = new javax.swing.JPanel();
        submitButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();

        
        infoLabel.setText("Student Information:");

        infoTextFill.setColumns(20);
        infoTextFill.setRows(5);
        jScrollPane1.setViewportView(infoTextFill);

        clearbutton.setText("jButton2");

        titleOfForm.setText("Student Form");

        studentNumberLabel.setText("Student Number:");

        studentNameLabel.setText("Student Name:");
        genderLabel.setText("Gender:");

        genderSelect.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Select", "Female", "Male", "Other"}));

        submitButton.setText("Submit");
        submitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                String number = studentNumberFill.getText().trim();
                String name = studentNameFill.getText().trim();
                String gender = (String) genderSelect.getSelectedItem();

                if (number.isEmpty() || name.isEmpty() || gender.equals("Select")) {
                    JOptionPane.showMessageDialog(null, "Please fill all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String line = number + "," + name + "," + gender;
                try (FileWriter fw = new FileWriter("students.txt", true);
         BufferedWriter bw = new BufferedWriter(fw)) {
        bw.write(line);
        bw.newLine();  
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(null, "Error saving student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

                studentNumberFill.setText("");
                studentNameFill.setText("");
                genderSelect.setSelectedIndex(0);

            }

        });

        clearButton.setText("Clear");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentNameFill.setText("");
                studentNumberFill.setText("");
                genderSelect.setSelectedIndex(0);

            }
        });

       
        this.setLayout(new BorderLayout());

        this.add(titleOfForm, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(4, 2));

        mainPanel.add(studentNumberPanel);
        mainPanel.add(studentNamePanel);
        mainPanel.add(genderPanel);
        mainPanel.add(infoPanel);
        mainPanel.add(actionPanel);

        this.add(mainPanel, BorderLayout.CENTER);

        
        studentNumberPanel.add(studentNumberLabel);
        studentNumberPanel.add(studentNumberFill);

        studentNamePanel.add(studentNameLabel);
        studentNamePanel.add(studentNameFill);

        genderPanel.add(genderLabel);
        genderPanel.add(genderSelect);

        infoPanel.setLayout(new BorderLayout());
        infoPanel.add(infoLabel, BorderLayout.NORTH);
        infoPanel.add(jScrollPane1, BorderLayout.CENTER);

        actionPanel.add(submitButton);
        actionPanel.add(clearButton);

      
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);

    }

}
