import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.*;

public class Main {
    public static boolean gameOpen = false;
    public static void main(String[] args) throws IOException 
    {
        

        ArrayList<String> checks = new ArrayList<>();
        

        File file = new File("ReminderApp\\src\\checks.txt");
        try (Scanner myReader = new Scanner(file)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                //System.out.println(data);
                checks.add(data);
            }
        } 
        catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        Runnable checkTasks = () -> {
            ArrayList<String> flaggedLines = new ArrayList<>();

            String line;
            ProcessBuilder pb = new ProcessBuilder("tasklist.exe");
            Process p = null;
            BufferedReader input = null;
            
            try {

                p = pb.start();
                input = new BufferedReader(new InputStreamReader(p.getInputStream()));
                while ((line = input.readLine()) != null) {
                    //System.out.println(line); 
                    for (String check : checks) {
                        if (line.toLowerCase().contains(check)) {
                            flaggedLines.add(line);
                        }
                    }
                }
                input.close();
            }
            catch (IOException e) {
                
            }
            if (flaggedLines.isEmpty()) {
                if (gameOpen) {
                    gameOpen = false;
                }
            }
            else if (!gameOpen) {
                for (String flaggedLine : flaggedLines) {
                    System.out.println(flaggedLine);
                }
                System.out.println("--------------------------");
                PopupPage.open();


                gameOpen = true;
            }   
            
        };


        //HomePage.open();
        PopupPage.open();

        ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();
        //executorService.scheduleAtFixedRate(checkTasks, 0, 5, TimeUnit.SECONDS);
        //JOptionPane.showMessageDialog(null, "This is your alert message!");
    }

    
    

    public static void killProcess(String processName) throws IOException
    { 
        //Runtime.getRuntime().exec("taskkill /IM " + processName);
    }

    //TODO: make a home page
}


