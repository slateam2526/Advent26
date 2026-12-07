
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day3 {
    public static void main(String[] args) {
        char[][] input = readCharsFromFile("day3.txt"); //Grace == 300
        long count = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input.length; j++) {
                //System.out.println("i: " + i + ", j: " + j + ", char: " + input[i][j]);
                if (input[i][j] == '#') {
                    
                    int c = findSquare(input, i, j);
                    if (c>=1) {
                        System.out.println("go i: " + i + ", j: " + j);
                        
                        count += c;
                        System.out.println("count: " + count);
                    }
                    
                }
            }
        }
        System.out.println(count);
    }

    public static int findSquare(char[][] intake, int x, int y) {
        int count = 0;
        
        // char[][] intake = input;
        try {
        for (int m = 1; m < intake.length - x; m ++) {
            //System.out.println("finding square");
            //System.out.println(intake[x][y+m]+ "" + intake[x+m][y+m] +""+ intake[x][y+m]);
            if(intake[x+m][y] == '#' && intake[x+m][y+m] == '#' && intake[x][y+m] == '#') {
                count++;
                // intake[x+i][y+i] = 'o';
                // intake[x][y+i] = 'o';
                // intake[x+i][y] = 'o';
                System.out.println("x: " + (x+m) + ", y: " + (y+m));
                System.out.println("go " + intake[x][y+m]+ "" + intake[x+m][y+m] +""+ intake[x][y+m]);
                
            }
        }
    }catch(Exception e) {System.out.println("caught!");}
        return count;
    }

    public static char[][] readCharsFromFile(String fileName) {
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

            char[][] lines = new char[lineCount][lineCount];
            Scanner myReader2 = new Scanner(myObj);
            int index = 0;
            while (myReader2.hasNextLine()) {
                String str = myReader2.nextLine();
                for (int i = 0; i < lineCount; i++) {
                    lines[index][i] = str.charAt(i);
                }
                index++;
            }
            myReader2.close();
            return lines;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            char[][] dummy = new char[1][1];
            return dummy;
        }
    }
}