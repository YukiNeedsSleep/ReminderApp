import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.swing.*;

public class PopupPage2 extends JFrame {
    public PopupPage2() {
        Container cp = getContentPane();
       
        addComponentsToPane(cp);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Alert!");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private static void addComponentsToPane(Container pane) {
        pane.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        c.anchor = GridBagConstraints.CENTER;
        c.insets = new Insets(1, 1, 1, 1);

        JLabel text = new JLabel("Give a short explanation.");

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

        JButton btnCount = new JButton("Submit");

        c.gridx = 2;
        c.gridy = 2;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.VERTICAL;


        pane.add(btnCount, c);

        btnCount.addActionListener(new ActionListener() {
            //private int count = 0;

            @Override
            public void actionPerformed(ActionEvent evt) {
                try (FileWriter myWriter = new FileWriter("ReminderApp\\logs.txt", true)) {
                    myWriter.write(textBox.getText() + "\n\n");
                    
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
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PopupPage2();
            }
        });
    }
    
}
