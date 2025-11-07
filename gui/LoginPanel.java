package project.gui;

import project.Socialise;
import project.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPanel extends JPanel {
    private JTextField userNameField;
    private JPasswordField passwordField; // Changed to JPasswordField for security
    private JButton loginButton;
    private Socialise socialise;
    private User currentUser;
    private SocialiseApp app;

    public LoginPanel(SocialiseApp app, Socialise socialise) {
        this.app = app;
        this.socialise = socialise;
        setLayout(new FlowLayout()); // Use GridLayout for better alignment

        // Username and Password fields
        add(new JLabel("Username: "));
        userNameField = new JTextField(10);
        add(userNameField);

        add(new JLabel("Password: "));
        passwordField = new JPasswordField(10); // Use JPasswordField
        add(passwordField);

        // Login button
        loginButton = new JButton("Login");
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userNameField.getText().trim(); // Trimmed
                String password = new String(passwordField.getPassword()).trim(); // Trimmed

                if(username.isEmpty()|| password.isEmpty()){
                  JOptionPane.showMessageDialog(app, "Username and Password cannot be empty ", "Error" , JOptionPane.ERROR_MESSAGE);
                  return;
                }
                if(socialise.login(username, password)){
                  currentUser = socialise.whoIsLoggedIn();
                  app.updateLoggedInUser(currentUser);
                  app.showView("Profile");
                  userNameField.setText("");
                  passwordField.setText("");
                }else{
                  JOptionPane.showMessageDialog(app, "Login Failed", "Error Message", JOptionPane.ERROR_MESSAGE);
                }
                
            }
        });
        add(loginButton);
    }
}