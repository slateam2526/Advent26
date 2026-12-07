import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day6 {
    public static void main(String[] args) {
        String[] input = readCharsFromFile("day6.txt");
        
    }

    public static String[] readCharsFromFile(String fileName) {
		try {
            File myObj = new File(fileName);
            Scanner myReader;
                    myReader = new Scanner(myObj);
            int lineCount = 0;

            while (myReader.hasNextLine()) {
                myReader.nextLine();
                lineCount++;
            }
            myReader.close();

            String[] lines = new String[lineCount];
            Scanner myReader2 = new Scanner(myObj);
            int index = 0;
            while (myReader2.hasNextLine()) {
                lines[index] = myReader2.nextLine();
                index++;
            }
            myReader2.close();
            return lines;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            String[] dummy = new String[1];
            return dummy;
        }
    }
}