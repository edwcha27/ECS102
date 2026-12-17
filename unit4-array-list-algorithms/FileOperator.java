import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class FileOperator {

    public static ArrayList<String> getStringData(String filename) {
        ArrayList<String> list = new ArrayList<String>();

        try {
            File myFile = new File(filename);
            Scanner fileReader = new Scanner(myFile);

            while (fileReader.hasNextLine()) {
                list.add(fileReader.nextLine());
            }

            fileReader.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
}