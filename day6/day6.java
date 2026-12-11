import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class day6 {
    public static void main(String[] args) {
        String[] inputStr = readCharsFromFile("day6.txt");
        ArrayList<Line> input = new ArrayList<>();
        for (String str : inputStr) {
            String[] tempSplit = str.split("-");
            ArrayList<Integer> points = new ArrayList<>();
            String[] pointsStr = tempSplit[1].split(",");
            for (String x : pointsStr) {
                points.add(Integer.valueOf(x));
            }
            input.add(new Line(Integer.valueOf(tempSplit[0]), points));
        }
        int a;
        for (Line maxer : input) {
            
        }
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