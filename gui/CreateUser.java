package project.gui;
import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

import project.Socialise;

public class CreateUser extends JPanel {
  private JTextField userNameField;
  private JTextField passwordField;
  private JButton createmember;
  private Socialise socialise;
  private SocialiseApp app;

  public CreateUser(SocialiseApp app, Socialise socialise){
    this.app = app;
    this.socialise = socialise;
    setLayout(new FlowLayout());

    add(new JLabel("Create Username:"));
    userNameField = new JTextField(10);
    add(userNameField);

    add(new JLabel("Create Password"));
    passwordField = new JTextField(10);
    add(passwordField);

    createmember = new JButton("Create member");
    createmember.addActionListener(new ActionListener(){
      public void actionPerformed(ActionEvent e){
        String username = userNameField.getText().trim();
        String password = passwordField.getText().trim();
        if (username.isEmpty() || password.isEmpty()) {
              JOptionPane.showMessageDialog(CreateUser .this, "Username and password cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
              return;
                }
        try{
          socialise.addNewMember(username, password);
          JOptionPane.showMessageDialog(CreateUser.this, "New member created");
          app.showView("Login");
          userNameField.setText("");
          passwordField.setText("");
        }catch(IllegalArgumentException ex){
          JOptionPane.showMessageDialog(CreateUser.this, ex.getMessage(), "Resgistration Error", JOptionPane.ERROR_MESSAGE);

        }
      }
    });

    add(createmember);

  }
  
}
