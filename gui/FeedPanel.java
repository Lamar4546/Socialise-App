package project.gui;
import java.awt.*;
import javax.swing.*;

import project.Socialise;

public class FeedPanel extends JPanel {

  public FeedPanel(Socialise socialise){
    setLayout(new BorderLayout());

    JLabel titleLabel = new JLabel("Feed", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
    add(titleLabel, BorderLayout.NORTH);

    JTextArea feedContent = new JTextArea("Feed content goes here...");
    feedContent.setEditable(false);
    add(new JScrollPane(feedContent), BorderLayout.CENTER);
    
  }


  
}
