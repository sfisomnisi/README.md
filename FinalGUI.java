/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tut.ac.za;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author Student
 */
public class FinalGUI extends JFrame {

    private JLabel nameLb, surnameLb, genderLb, courseLb, levelLb;
    private JTextField nameFd, surnameFd;
    private JTextArea textArea;
    private JRadioButton femaleBtn, maleBtn;
    private ButtonGroup groupGenderBtn;
    private Checkbox courseBox;
    private JButton saveBtn, displayBtn, clearBtn;
    private JComboBox<String> level;
    private JMenu helpMenu, aboutMenu;
    private JMenuBar menuBar;
    private JMenuItem keyboardItem, tvItem, chargeItem, aboutItem;

    public FinalGUI() {
        setTitle("Final Examination");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);

        // =============== MENU BAR ===============
        menuBar = new JMenuBar();
        helpMenu = new JMenu("Help");
        aboutMenu = new JMenu("About");

        keyboardItem = new JMenuItem("Keyboard");
        tvItem = new JMenuItem("Television");
        chargeItem = new JMenuItem("Charges");
        aboutItem = new JMenuItem("About Us");

        helpMenu.add(keyboardItem);
        helpMenu.add(tvItem);
        helpMenu.add(chargeItem);
        aboutMenu.add(aboutItem);

        menuBar.add(helpMenu);
        menuBar.add(aboutMenu);
        setJMenuBar(menuBar);

        // =============== INPUT LABELS AND FIELDS ===============
        nameLb = new JLabel("Name:");
        surnameLb = new JLabel("Surname:");
        genderLb = new JLabel("Gender:");
        courseLb = new JLabel("Course:");
        levelLb = new JLabel("Select level:");

        nameFd = new JTextField(15);
        surnameFd = new JTextField(15);

        // Gender buttons
        femaleBtn = new JRadioButton("Female");
        maleBtn = new JRadioButton("Male");
        groupGenderBtn = new ButtonGroup();
        groupGenderBtn.add(maleBtn);
        groupGenderBtn.add(femaleBtn);

        // Course checkbox
        courseBox = new Checkbox("Java Programming");

        // ComboBox (no array used)
        level = new JComboBox<>();
        level.addItem("Level 1");
        level.addItem("Level 2");
        level.addItem("Level 3");

        // Text area + scroll
        textArea = new JTextArea(10, 40);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Buttons
        saveBtn = new JButton("Save");
        displayBtn = new JButton("Display");
        clearBtn = new JButton("Clear");

        // =============== PANELS ===============
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.add(nameLb);
        formPanel.add(nameFd);
        formPanel.add(surnameLb);
        formPanel.add(surnameFd);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(genderLb);
        genderPanel.add(maleBtn);
        genderPanel.add(femaleBtn);
        formPanel.add(genderPanel);

        JPanel coursePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        coursePanel.add(courseLb);
        coursePanel.add(courseBox);
        formPanel.add(coursePanel);

        JPanel levelPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        levelPanel.add(levelLb);
        levelPanel.add(level);
        formPanel.add(levelPanel);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(saveBtn);
        buttonPanel.add(displayBtn);
        buttonPanel.add(clearBtn);
        
        saveBtn.addActionListener(new saveToFileListerner());
        displayBtn.addActionListener(new displayInformationListerner());
        clearBtn.addActionListener(new clearFieldsListerner());

        // =============== ADD TO FRAME ===============
        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private class saveToFileListerner implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            /*
            String name = nameFd.getText().trim();
            String surname = surnameFd.getText().trim();
            String gender = "";
            
            if(maleBtn.isSelected()){
                gender = "Male";
            }else if(femaleBtn.isSelected()){
                gender = "Female";
            }
            
            String course = "";
            
            if(courseBox.getState()){
                course = "Enrolled in javaProgramming";
            }else{
                course = "course not enroll";
            }
            
            String selectLevel = (String) level.getSelectedItem();
            
            String conctat = name + "|" + surname + "|" + gender + "|" + course + "|" + selectLevel;
            
            if(name.isEmpty() || surname.isEmpty() || gender.isEmpty() || course.isEmpty() || selectLevel.isEmpty()){
                JOptionPane.showMessageDialog(null, "Enter all fields", "Incomplete information",JOptionPane.ERROR_MESSAGE);
            }else{
                try {
                    File file = new File("file.txt");
                    
                    FileWriter fw = new FileWriter(file,true);
                    BufferedWriter bw = new BufferedWriter(fw);
                    
                    bw.write(conctat);
                    bw.newLine();
                    bw.close();
                    
                    JOptionPane.showMessageDialog(null, "Succesfully! saved");
                    
                } catch (IOException ex) {
                    JOptionPane.showConfirmDialog(null, ex.getMessage());
                } 
            } */
            
            String name = nameFd.getText().trim();
            String surname = surnameFd.getText().trim();
            String gender = "";
            
            if (maleBtn.isSelected()){
                gender = "male";
            }else if(femaleBtn.isSelected()){
                gender = "female";
            }
            String course = "";
            if(courseBox.getState()){
                course = "Enrolled in java programme";
            }else{
                course = "Course not enrolled";
            }
            String selectedLevel = (String) level.getSelectedItem();
            
            String message = name + surname + gender + course + selectedLevel;
            
            if(name.isEmpty() || surname.isEmpty() ||  gender.isEmpty() ||course.isEmpty() || selectedLevel.isEmpty()){
                JOptionPane.showConfirmDialog(null, "Enter all filds", "Error", JOptionPane.ERROR_MESSAGE);
            }else {
                try {
                    File file = new  File("file.txt");
                    FileWriter fw = new FileWriter(file,true);
                    BufferedWriter br = new BufferedWriter(fw);
                    
                    br.write(message);
                    br.newLine();
                    br.close();
                    
                    JOptionPane.showConfirmDialog(null, "Sucessfully Saved");
                    
                } catch (IOException ex) {
                    JOptionPane.showConfirmDialog(null, ex.getMessage());
                }
            }
        }
    }
    
    private class displayInformationListerner implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            /*textArea.setText("");
            File file = new File("file.txt");
            
            if (!file.exists()) {
                JOptionPane.showMessageDialog(null, "File does not exist!!");
            }else{
                try {
                    FileReader fr = new FileReader(file);
                    BufferedReader br = new BufferedReader(fr);
                    
                    String line = br.readLine();
                    while(line != null){
                        textArea.append(line + "\n");
                        line = br.readLine();
                    }
                    br.close();
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }*/
            
            textArea.setText("");
            File file = new  File("file.txt");
            if(!file.exists()){
                JOptionPane.showConfirmDialog(null, "File does not exist");
            }else {
                try {
                    FileReader fr = new FileReader(file);
                    BufferedReader br = new BufferedReader(fr);
                    
                    String line = br.readLine();
                    while(line != null){
                        textArea.setText("");
                        textArea.append(line + "\n");
                        line = br.readLine();
                    }
                    br.close();
                    
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
            
        } 
    }
    
    private class clearFieldsListerner implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            /*nameFd.setText("");
            surnameFd.setText("");
            groupGenderBtn.clearSelection();
            courseBox.setState(false);
            level.setSelectedIndex(0);
            textArea.setText("");*/
            
            nameFd.setText("");
            surnameFd.setText("");
            groupGenderBtn.clearSelection();
            courseBox.setState(false);
            level.setSelectedItem(0);
            level.setSelectedIndex(0);
            textArea.setText("");
        }
        
    }
}