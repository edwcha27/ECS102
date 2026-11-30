import java.io.*;
import java.util.Scanner;
public class FileRead {
    private String user = "";
    private int total = 0;

    public FileRead(String filename) throws Exception {
        File f = new File(filename);
        Scanner s = new Scanner(f);
        while(s.hasNextLine()){
            String line = s.nextLine();
            String[] tokens = line.split(",");
            if(user.equals("") || !user.equals(tokens[0])){
                user = tokens[0];
                total = 0;
                total = total + Integer.parseInt(tokens[2]);
            }else if (user.equals(tokens[0])){
                total = total + Integer.parseInt(tokens[2]);
            } 
            
            //0 and 2

        }

    }

}