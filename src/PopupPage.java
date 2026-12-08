import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.swing.*;

public class PopupPage extends JFrame {
    public PopupPage() {
        //AWT container setup

        Container cp = getContentPane();
       
        addComponentsToPane(cp);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Alert!");
        setSize(500, 200);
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
        JLabel textBox = new JLabel("Why have you opened this game?");

        //gridx, gridy, gridwidth, gridheight are all relative; the numbers themselves don't actually mean anything
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;

        pane.add(textBox, c);

        
        //dropdown menu, eventually will be able to save custom choices and use them here. 
        //for now they are hard coded to be the ones that I want
        String dropDownChoices[] = { "Fun", "Avoidance", "Coping", "Autopilot"};

        JComboBox<String> dropDown = new JComboBox<String>(dropDownChoices);

        //a user can input any answer they want, in case a specific instance 
        //requires an option that isn't present
        dropDown.setEditable(true);

        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 1;
        c.fill = GridBagConstraints.BOTH;

        pane.add(dropDown, c);

        //Submit button to go to the next window
        JButton btnCount = new JButton("Submit");

        c.gridx = 1;
        c.gridy = 1;
        c.fill = GridBagConstraints.BOTH;


        pane.add(btnCount, c);

        btnCount.addActionListener(new ActionListener() {
            
            //override the original method to do something we want instead
            @Override
            public void actionPerformed(ActionEvent evt) {
                //we write the date and time of when the window is closed
                //and the choice that was selected in the dropDown menu in logs.txt
                try (FileWriter myWriter = new FileWriter("ReminderApp\\logs.txt", true)) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
                    myWriter.write("At " + LocalTime.now().format(formatter) + ":   " 
                                        + dropDown.getSelectedItem().toString() + "\n");

                    //Then close the window and open up the next one 
                    Window window = SwingUtilities.getWindowAncestor(pane);
                    window.dispose();
                    PopupPage2.open();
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
                new PopupPage();
            }
        });
    }
    
}
