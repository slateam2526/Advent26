
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day126b {
    public static void main(String[] args) {
        //take2();
        take1();
        }
            
        

        
    

    public static void take1() { //186276, 193050
        int[] input = readIntsFromFile("day126.txt");
        int[] counter = new int[1001];
        for (int i = 0; i < input.length; i++) {
            counter[input[i]]++;
            //System.out.println(counter[input[i]]);
            //System.out.println(input[i]);
        }
        long total = 1;
        int high1 = 0;
        int high2 = 0;
        int high3 = 0;
        int checker = 1;
        int highind1 = 0;
        int highind2 = 0;
        int highind3 = 3;
        while (high3 == 0){
            for (int i = 0; i < counter.length; i ++) {
                if (counter[i]==checker) {
                    high3 = high2;
                    high2 = high1;
                    high1 = checker;
                    highind3 = highind2;
                    highind2 = highind1;
                    highind1 = i;
                }
            }
            checker ++;
        }
        // int maxVal = 0;
        // int maxInd = 0;
        // int prevMaxInd = -1;
        // int prevprevMaxInd = -1;
        // for (int j = 0; j < 3; j++){
        //     for (int i = 0; i < counter.length; i++){
        //         if (maxVal < counter[i] && i != prevMaxInd && i != prevprevMaxInd) {
        //             maxVal = counter[i];
        //             maxInd = i;
        //             System.out.println("maxInd: " + maxInd + ", maxVal: " + maxVal);
        //         }
        //         //System.out.println("maxInd: " + maxInd + ", maxVal: " + maxVal);
        //     }
        //     total *= maxInd;
        //     prevprevMaxInd = prevMaxInd;
        //     prevMaxInd = maxInd;
            
        //     System.out.println("maxInd: " + maxInd + ", maxVal: " + maxVal);
        //     System.out.println("prevMaxInd: " + prevMaxInd + ", prevprevMaxInd: " + prevprevMaxInd);
        //     maxVal = 0;
        //     maxInd = 0;
        // }
        System.out.println(highind1*highind2*highind3);
        System.out.println(highind1+" "+highind2+" "+highind3);
    }

    public static int[] readIntsFromFile(String fileName) {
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

            int[] lines = new int[lineCount];
            Scanner myReader2 = new Scanner(myObj);
            int index = 0;
            while (myReader2.hasNextLine()) {
                int data = Integer.parseInt(myReader2.nextLine());
                lines[index] = data;
                index++;
            }
            myReader2.close();
            return lines;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            int[] dummy = new int[1];
            return dummy;
        }
            
    }
}