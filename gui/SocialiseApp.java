package project.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//import project.RegularPost;
//import project.ResharedPost;
import project.Socialise;
import project.User;
//import project.enums.PostAudience;
import project.enums.PageAlgorithm;

public class SocialiseApp extends JFrame {
    private Socialise socialise;
    private CardLayout cardPanel;
    private JPanel mainPanel;
    private User currentUser;
   
    
    public SocialiseApp() {
        socialise = new Socialise("SocialiseApp", PageAlgorithm.Popular);

        setTitle("Socialise App");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Initialize main panel with CardLayout
        cardPanel = new CardLayout();
        mainPanel = new JPanel(cardPanel);


        // Add panels to main panel
        mainPanel.add(new LoginPanel(this, socialise), "Login");
        mainPanel.add(new FeedPanel(socialise), "Feed");
        mainPanel.add(new CreatePostPanel(this, socialise), "CreatePost");
        mainPanel.add(new CreateUser(this,socialise), "Register");

        // Add main panel and nav bar
        add(mainPanel, BorderLayout.CENTER);
        add(createNavBar(), BorderLayout.SOUTH);

        // Show login screen by default
        cardPanel.show(mainPanel, "Login");
    }

    private JPanel createNavBar() {
        JPanel navBar = new JPanel(new GridLayout(1, 3));
        JButton registerButton = new JButton("Register");
        JButton loginButton = new JButton("Login");
        JButton feedButton = new JButton("Feed");
        JButton createPost = new JButton("Create Post");
        JButton profileButton = new JButton("Profile");

        // Add nav buttons actions
        registerButton.addActionListener(new ActionListener() {
          public void actionPerformed(ActionEvent e) {
              cardPanel.show(mainPanel, "Register");
          }
      });

        loginButton.addActionListener(new ActionListener() {
          public void actionPerformed(ActionEvent e) {
              cardPanel.show(mainPanel, "Login");
          }
      });

        feedButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardPanel.show(mainPanel, "Feed");
            }
        });

        createPost.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardPanel.show(mainPanel, "CreatePost");
            }
        });

        profileButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
              if(currentUser == null){
                JOptionPane.showMessageDialog(null, "No user is logged in", "Error", JOptionPane.ERROR_MESSAGE);
              }else{
                JPanel profilePanel = currentUser.display();
                mainPanel.add(profilePanel, "Profile");
                cardPanel.show(mainPanel, "Profile");
              }
                
            }
        });

        navBar.add(registerButton);
        navBar.add(loginButton);
        navBar.add(feedButton);
        navBar.add(createPost);
        navBar.add(profileButton);

        return navBar;
    }

    // Method to update the logged-in user and refresh panels
    public void updateLoggedInUser (User newUser ) {
      this.currentUser = newUser;
      if(newUser != null){
        System.out.println("Logged in as: " + newUser.getUsername());
      }else{
        System.out.println("No user is logged in. ");
      }
     JPanel profiPanel = newUser.display();
     mainPanel.add(profiPanel, "Profile");
          }
      
          public void showView(String viewName) {
        cardPanel.show(mainPanel, viewName);
    }
    
}
