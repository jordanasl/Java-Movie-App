package gui;

import api.*;
import api.Movie;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class LoginGUI extends JFrame {

    private JTextField fullNameField;
    private JTextField usernameField;
    private JTextField passwordField;
    private JLabel statusLabel;

    public LoginGUI() {
        setTitle("Start page");
        setSize(500, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());



        JPanel formPanel = new JPanel(new GridLayout(5, 2));
        formPanel.add(new JLabel("Ονοματεπώνυμο:"));
        fullNameField = new JTextField();
        formPanel.add(fullNameField);

        formPanel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        formPanel.add(usernameField);

        formPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        // New label and dropdown for user type
        formPanel.add(new JLabel("Εγγραφή ως:"));
        JComboBox<String> userTypeComboBox = new JComboBox<>(new String[]{"Διαχειριστής", "Συνδρομητης"});
        formPanel.add(userTypeComboBox);

        JButton loginButton = new JButton("Έχετε εγγραφεί ήδη?Σύνδεση");
        JButton registerButton = new JButton("Εγγραφή");
        User a = new User();
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createLoginFrame();
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                User user = new User();
                user.setFullName(fullNameField.getText());
                user.setUsername(usernameField.getText());
                user.setPassword(passwordField.getText());
                user.setRole((String) userTypeComboBox.getSelectedItem());

                Register register = new Register();

                if(user.getFullName().length() < 1 || user.getUsername().length() <1 || user.getPassword().length()<1){
                    statusLabel.setText("Παρακαλώ συμπληρώστε όλα τα πεδία");

                }
                else{
                    if (register.checkUsernameExists(user.getUsername())) {
                        statusLabel.setForeground(Color.RED);
                        statusLabel.setText("Το username υπάρχει ήδη");
                        usernameField.setText(null);
                    } else {
                        statusLabel.setForeground(Color.GREEN);
                        statusLabel.setText("Εγγεγραφήκατε επιτυχώς ως" + user.getRole());
                        register.registerUser(user.getFullName(), user.getUsername(), user.getPassword(), user.getRole());
                    }

                }



            }
        });

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2));
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        statusLabel = new JLabel("Σε περίπτωση Login δεν χρειάζεται να συμπληρώσεις το πρώτο πεδίο");
        statusLabel.setHorizontalAlignment(JLabel.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        add(formPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }


    protected static void showSuccessWindow() {
        JFrame successFrame = new JFrame("Success Window");
        successFrame.setSize(650, 200);

        // Create buttons
        JButton button1 = new JButton("Προσθήκη ταινίας/σειράς/σεζόν/επεισοδίων");
        JButton button2 = new JButton("Επεξεργασία ταινίας/σειράς/σεζόν/επεισοδίων");
        JButton button3 = new JButton("Διαγραφή ταινίας/σειράς/σεζόν/επεισοδίων");
        JButton button4 = new JButton("Αναζήτηση ταινιών και σειρών");

        // Add action listeners if needed
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InsertContent();
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleButtonClick();
            }
        });

        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Handle button 3 click
            }
        });

        button4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Handle button 4 click
            }
        });

        // Create a panel with a grid layout
        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(button1);
        panel.add(button2);
        panel.add(button3);
        panel.add(button4);

        // Add the panel to the content pane
        successFrame.getContentPane().add(panel);

        successFrame.setVisible(true);
    }

    private static void handleButtonClick() {
        JFrame editFrame = new JFrame("Edit Window");
        editFrame.setSize(650, 200);

        // Create labels and text fields
        JLabel[] labels = new JLabel[6];
        JTextField[] textFields = new JTextField[6];

        for (int i = 0; i < 6; i++) {
            labels[i] = new JLabel("Panel " + (i + 1) + ":");
            textFields[i] = new JTextField();
        }

        // Create a panel with a grid layout
        JPanel panel = new JPanel(new GridLayout(3, 4, 5, 5)); // Adjust rows, columns, and gaps as needed

        // Add labels and text fields to the panel
        for (int i = 0; i < 6; i++) {
            panel.add(labels[i]);
            panel.add(textFields[i]);
        }

        // Add the panel to the content pane
        editFrame.getContentPane().add(panel);

        editFrame.setVisible(true);
    }
    private static void createLoginFrame() {
        JFrame loginFrame = new JFrame("Login");
        loginFrame.setSize(600, 200);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();



        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        JLabel message = new JLabel();
        message.setText("");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Login l = new Login();
                User user = new User();
                user.setUsername(usernameField.getText());
                user.setPassword(passwordField.getText());

                if(l.authenticateUser(user.getUsername(), user.getPassword())){
                    Login login = new Login();
                    if(login.isAdmin(usernameField.getText())){
                        showSuccessWindow();
                    }
                    else{
                        System.out.println("Συνδρομητής");
                    }

                }
                else{
                    message.setForeground(Color.RED);
                    message.setText("Λανθασμένο username η password");
                }

            }
        });

        panel.add(loginButton);
        panel.add(message);

        loginFrame.getContentPane().add(panel);
        loginFrame.setVisible(true);
    }
    private static void InsertContent() {
        JFrame contentFrame = new JFrame("Insert Content");
        contentFrame.setSize(800, 600);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextField titleField = new JTextField();
        JTextField descriptionTextArea = new JTextField();
        JComboBox<String> suitabilityComboBox = new JComboBox<>(new String[]{"Ναι", "Όχι"});
        JTextField releaseYearField = new JTextField();
        JTextField durationField = new JTextField();
        JComboBox<String> categoryComboBox = new JComboBox<>(new String[]{"Τρόμου", "Δράμα", "Επιστημονικής Φαντασίας", "Κωμωδία", "Δράσης"});
        JTextField actorsField = new JTextField();

        // Additional JTextFields and JLabels
        JTextField additionalField1 = new JTextField();
        JTextField additionalField2 = new JTextField();
        JTextField additionalField3 = new JTextField();
        JTextField additionalField4 = new JTextField();

        JLabel additionalLabel1 = new JLabel("Additional Field 1:");
        JLabel additionalLabel2 = new JLabel("Additional Field 2:");
        JLabel additionalLabel3 = new JLabel("Additional Field 3:");
        JLabel additionalLabel4 = new JLabel("Additional Field 4:");

        JButton submitButton = new JButton("Καταχώρηση Ταινίας");
        JButton seriesSubmitButton = new JButton("Καταχώρηση Σειράς");

        panel.add(new JLabel("Τίτλος:"));
        panel.add(titleField);

        panel.add(new JLabel("Περιγραφή:"));
        panel.add(new JScrollPane(descriptionTextArea));

        panel.add(new JLabel("Καταλληλότητα:"));
        panel.add(suitabilityComboBox);

        panel.add(new JLabel("Έτος Πρώτης Προβολής:"));
        panel.add(releaseYearField);

        panel.add(new JLabel("Διάρκεια (λεπτά):"));
        panel.add(durationField);

        panel.add(new JLabel("Κατηγορία:"));
        panel.add(categoryComboBox);

        panel.add(new JLabel("Πρωταγωνιστές:"));
        panel.add(actorsField);

        // Adding additional JLabels and JTextFields
        panel.add(additionalLabel1);
        panel.add(additionalField1);

        panel.add(additionalLabel2);
        panel.add(additionalField2);

        panel.add(additionalLabel3);
        panel.add(additionalField3);

        panel.add(additionalLabel4);
        panel.add(additionalField4);

        JLabel messageLabel = new JLabel("okk");
        panel.add(messageLabel);

        // Adding both buttons
        panel.add(submitButton);
        panel.add(seriesSubmitButton);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AddContent a = new AddContent();
                String title = titleField.getText();
                String description = descriptionTextArea.getText();
                String appropriateness = (String) suitabilityComboBox.getSelectedItem();
                String year = releaseYearField.getText();
                String duration = durationField.getText();
                String category = (String) categoryComboBox.getSelectedItem();
                String actor = actorsField.getText();

                if (title.isEmpty() || description.isEmpty() || year.isEmpty() || duration.isEmpty() || actor.isEmpty()) {
                    setMessageText(messageLabel, "Μην αφήνετε κενά πεδία", Color.RED);
                } else {
                    // Call your method with all the fields
                    a.addMovie(title, description, appropriateness, year, duration, category, actor);

                    setMessageText(messageLabel, "Επιτυχής καταχώρηση", Color.GREEN);
                }
            }
        });

        // ActionListener for "Καταχώρηση Σειράς" button
        seriesSubmitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //κάνω και άλλα
            }
        });

        contentFrame.getContentPane().add(panel);
        contentFrame.setVisible(true);
    }


    private static void setMessageText(JLabel label, String text, Color color) {
        label.setText(text);
        label.setForeground(color);
    }



}
