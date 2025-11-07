package project.gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import project.RegularPost;
import project.ResharedPost;
import project.Socialise;
import project.User;
import project.enums.PostAudience;

public class CreatePostPanel extends JPanel{
  private User loggedInUser;
  private Socialise socialise;
  private SocialiseApp app;
  

  public CreatePostPanel(SocialiseApp app, Socialise socialise){
    this.socialise = socialise;
    setLayout(new FlowLayout());

    JTextArea postContent = new JTextArea(5, 30);
    postContent.setLineWrap(true);
    postContent.setWrapStyleWord(true);
    add(new JScrollPane(postContent));


    // dropdown for audience selection
    JComboBox<PostAudience> audienceComboBox = new JComboBox<>(PostAudience.values());
    audienceComboBox.setSelectedIndex(0);
    add(new JLabel("Select Audience"));
    add(audienceComboBox);

    //post Button
    JButton postButton = new JButton("Post");
    postButton.addActionListener(new ActionListener(){
      public void actionPerformed(ActionEvent e){
        String content = postContent.getText();
        PostAudience selectAudience = (PostAudience) audienceComboBox.getSelectedItem();
        //validate input
        if(content.isEmpty()){
          JOptionPane.showMessageDialog(CreatePostPanel.this, "Post Content cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
        }else{
          RegularPost newPost = new RegularPost(selectAudience);
          newPost.addText(content);
          socialise.logNewPost(newPost);
          JPanel postPanel = newPost.display();
          add(postPanel);
          revalidate();
          repaint();
            JOptionPane.showMessageDialog(CreatePostPanel.this, "Post Created", "Success", JOptionPane.INFORMATION_MESSAGE);
            postContent.setText("");
        }
          }
    });

    JButton resharedPosts = new JButton("Reshare");
    resharedPosts.addActionListener(new ActionListener(){
      public void actionPerformed(ActionEvent e){
        String postIDStr = JOptionPane.showInputDialog("Enter Post ID to Reshare:" );
        try{
          int postID = Integer.parseInt(postIDStr);
          if(socialise.postExists(postID)){
            ResharedPost resharedPost = new ResharedPost(PostAudience.Followers, postID);
            socialise.logNewPost(resharedPost);
            JPanel resharePostPanel = resharedPost.display();
            add(resharePostPanel);
            revalidate();
            repaint();
            JOptionPane.showMessageDialog(CreatePostPanel.this, "Post reshared");
          }else{
            JOptionPane.showMessageDialog(CreatePostPanel.this, "Post does not exist!");
          }
        }catch(NumberFormatException ex){
          JOptionPane.showMessageDialog(CreatePostPanel.this, "Invaild Post");
        }
      }
    });




    add(postButton);
    add(resharedPosts);

  }

  public void updateLoggedInUser(User newUser){
    this.loggedInUser = newUser;
  }

  

}
