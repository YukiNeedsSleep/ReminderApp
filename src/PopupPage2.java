import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.*;

public class PopupPage2 extends JFrame {
    public PopupPage2() {
        //AWT container setup

        Container cp = getContentPane();
       
        addComponentsToPane(cp);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Alert!");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private static void addComponentsToPane(Container pane) {

        //adding each individual component to the window
        pane.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        c.anchor = GridBagConstraints.CENTER;
        c.insets = new Insets(1, 1, 1, 1);

        //textbox to tell the purpose of the window
        JLabel text = new JLabel("Give a short explanation.");

        //gridx, gridy, gridwidth, gridheight are all relative; the numbers themselves don't actually mean anything
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 3;
        c.fill = GridBagConstraints.HORIZONTAL;

        pane.add(text, c);


        TextArea textBox = new TextArea();
        textBox.setEditable(true);

        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 3;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;

        pane.add(textBox, c);

        //Submit button to go to the next window
        JButton btnCount = new JButton("Submit");

        c.gridx = 2;
        c.gridy = 2;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.VERTICAL;


        pane.add(btnCount, c);

        btnCount.addActionListener(new ActionListener() {
            
            //override the original method to do something we want instead
            @Override
            public void actionPerformed(ActionEvent evt) {
                //we write the user's response into logs.txt
                try (FileWriter myWriter = new FileWriter("ReminderApp\\logs.txt", true)) {
                    myWriter.write(textBox.getText() + "\n\n");
                    
                    //then close the window
                    Window window = SwingUtilities.getWindowAncestor(pane);
                    window.dispose();
                    //System.out.println("Successfully wrote to the file.");
                } catch (IOException e) {
                    System.out.println("An error occurred.");
                    e.printStackTrace();
                }
            }
        });
    }

    public static void open() {
        //when open() is called, we create a new PopupPage object and put it on top of the swing scheduler
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PopupPage2();
            }
        });
    }
    
}
