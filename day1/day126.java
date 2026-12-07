
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day126 {
    public static void main(String[] args) {
        //take2();
        take1();
        }
            
        public static void take2() {
            int ind1 = 0;
                int ind2 = 0;
                int ind3 = 0;
            int[] input = readIntsFromFile("day126a.txt");
            for (int i = 10; i < 1000; i++) {
                int high1 = 0;
                int high2 = 0;
                int high3 = 0;
                
                int count = 0;
                for (int j = 0; j < input.length; j++) {
                    if (input[j] == i) {
                        count ++;
                    }
                }
                if (count > high1) {
                    ind3 = ind2;
                    ind2 = ind1;
                    ind1 = i;
                    high3 = high2;
                    high2 = high1;
                    high1 = count;
                }

            }
            System.out.println(ind1*ind2*ind3);
        }

        
    

    public static void take1() { //186276
        int[] input = readIntsFromFile("day126.txt");
        int[] counter = new int[1001];
        for (int i = 0; i < input.length; i++) {
            counter[input[i]]++;
            //System.out.println(counter[input[i]]);
            //System.out.println(input[i]);
        }
        long total = 1;
        int maxVal = 0;
        int maxInd = 0;
        int prevMaxInd = -1;
        int prevprevMaxInd = -1;
        for (int j = 0; j < 3; j++){
            for (int i = 0; i < counter.length; i++){
                if (maxVal < counter[i] && i != prevMaxInd && i != prevprevMaxInd) {
                    maxVal = counter[i];
                    maxInd = i;
                    System.out.println("maxInd: " + maxInd + ", maxVal: " + maxVal);
                }
                //System.out.println("maxInd: " + maxInd + ", maxVal: " + maxVal);
            }
            total *= maxInd;
            prevprevMaxInd = prevMaxInd;
            prevMaxInd = maxInd;
            
            System.out.println("maxInd: " + maxInd + ", maxVal: " + maxVal);
            System.out.println("prevMaxInd: " + prevMaxInd + ", prevprevMaxInd: " + prevprevMaxInd);
            maxVal = 0;
            maxInd = 0;
        }
        System.out.println(total);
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