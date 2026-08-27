import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Scanner;
//import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) throws IOException 
    {
        Runnable checkTasks = () -> {
            
           
            ArrayList<String> checks = new ArrayList<>();
            ArrayList<String> flaggedLines = new ArrayList<>();

            File file = new File("src/checks.txt");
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

            for (String flaggedLine : flaggedLines) {
                System.out.println(flaggedLine);
            }
            System.out.println("--------------------------");
        };


        //HomePage.open();
        PopupPage.open();

        //ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();
        //executorService.scheduleAtFixedRate(checkTasks, 0, 5, TimeUnit.SECONDS);
        //JOptionPane.showMessageDialog(null, "This is your alert message!");
    }

    
    

    public static void killProcess(String processName) throws IOException
    { 
        //Runtime.getRuntime().exec("taskkill /IM " + processName);
    }

    //TODO: make a basic UI
}


