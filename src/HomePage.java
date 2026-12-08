import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.swing.*;

public class HomePage extends JFrame {
    public HomePage() {
        //AWT container setup

        Container cp = getContentPane();
       
        addComponentsToPane(cp);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Game App");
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

        
        JLabel textBox = new JLabel("Why have you opened this game?");

        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;

        pane.add(textBox, c);

        
        String dropDownChoices[] = { "Fun", "Avoidance", "Coping", "Autopilot"};

        JComboBox<String> dropDown = new JComboBox<String>(dropDownChoices);
        dropDown.setEditable(true);

        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 1;
        c.fill = GridBagConstraints.BOTH;

        pane.add(dropDown, c);

        JButton btnCount = new JButton("Submit");

        c.gridx = 1;
        c.gridy = 1;
        c.fill = GridBagConstraints.BOTH;


        pane.add(btnCount, c);

        btnCount.addActionListener(new ActionListener() {
            //private int count = 0;

            @Override
            public void actionPerformed(ActionEvent evt) {
                try (FileWriter myWriter = new FileWriter("ReminderApp\\logs.txt", true)) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
                    myWriter.write("At " + LocalTime.now().format(formatter) + ":   " + dropDown.getSelectedItem().toString() + "\n");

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
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new HomePage();
            }
        });
    }
    
}
