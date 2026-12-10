import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
public class day10 {
    
//north, east, south, west, 1 is wall
    public static void main(String[] args) {
        boolean[][][] maze = processFileCreateMazeBinary("input.txt");
        print1D(directions((byte) 4));
        int[] start = new int[2];
        start[0] = 0;
        for (int i=0; i <maze.length; i++) {
            if (maze[0][i][0]) {
                System.out.println(i);
                start[1] = i;
                maze[0][i][1] = false;
            }
        }
        char[] rose = {'N', 'E', 'S', 'W','N', 'E', 'S', 'W','N', 'E', 'S', 'W','N', 'E', 'S', 'W'};
        print1D(start);
        go2(maze, start, 1050, rose);
    }

    public static int[][] toFloodable(byte[][] maze, int[] start) {
        int[][] map = new int[maze.length][maze[0].length];
        ArrayList<int[]> coordStack = new ArrayList<>(0);
        boolean notDone = true;
        coordStack.add(start);
        int num = 0 ;
        while (notDone) {
            while (coordStack.size() != 0) {
                int[] coord = coordStack.remove(0);
                int r = coord[0];
                int c = coord[1];
                boolean[] compass = directions(maze[r][coord[1]]);
                if (!compass[0]) {
                    map[r][c+1] = num +1;

                }


            }
        }
    }

    public static ArrayList<boolean[][][]> intake(String filepath) {
        File file = new File(filepath);
        ArrayList<boolean[][][]> ret = new ArrayList<>(0);
        String[] strArr = new String[95];
        int i = 0;
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                //System.out.println(line); <- for testing if scanner works
                strArr[i] = line;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int startr = 0;
        int startl = 0;
        int height = 0;
        int width = 0;
        for (int j = 0; j < 26; j ++) {
            width = (strArr[startr+1].length() - 1)/ctrlF(strArr[startr + 1], '@');
            while (strArr[startr].contains("#")) {
                height++;
            }
            
        }
    }

    public static int ctrlF(String str, char c) {
        int count = 0;
        for (int i = 0; i < str.length(); i ++) {
            if (str.charAt(i) == c) {
                count++;
            }
        }
        return count;
    }

    public static boolean[][][] processFileCreateMazeBinary(String filepath) { //zero is a wall
        File file = new File(filepath);
        ArrayList<boolean[]> tempList = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                //System.out.println(line); <- for testing if scanner works
                String[] str = line.split(" ");
                boolean[] tempBool = new boolean[4];
                for (int i = 0; i < 4; i++) {
                    if(str[i].equals("0")) {
                        tempBool[i] = false;
                    } else {
                        tempBool[i] = true;
                    }
                }
                tempList.add(tempBool);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int dims = (int) Math.sqrt(tempList.size()); //dims short for dimensions
        boolean[][][] maze = new boolean[dims][dims][4];
        for (int r = 0; r <maze.length; r++){
            for (int c = 0; c <maze[0].length; c++) {
                maze[r][c] = tempList.remove(0);
            }
        }
        return maze;
    }

    public static byte[][] processFileCreateMaze(String filepath) {
        File file = new File(filepath);
        ArrayList<Byte> tempList = new ArrayList<Byte>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                //System.out.println(line); <- for testing if scanner works
                tempList.add(Byte.parseByte(line));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int dims = (int) Math.sqrt(tempList.size()); //dims short for dimensions
        byte[][] maze = new byte[dims][dims];
        for (int r = 0; r <dims; r++){
            for (int c = 0; c <dims; c++) {
                maze[r][c] = tempList.remove(0);
            }
        }
        return maze;
    }
    
    public static boolean[] directions(byte num) {
        String bin = Integer.toBinaryString(num);
        //System.out.println(bin);
        boolean[] compass = new boolean[4];
        while (bin.length() < 4) {
            bin = "0" + bin;
        }
        //System.out.println(bin);
        int j =3;
        for(int i =0;i<4;i++) {
            if (bin.charAt(i)=='1') {
                compass[j] = true;
            }
            j--;
        }
        return compass;
    }

        public static int[] go2(boolean[][][] maze, int[] pointer, int face, char[] rose) {
        int r = pointer[0];
        int c = pointer[1];
        for(int i = 0; i <200; i++) {
        face = face % 4;
            switch (face) {
                case 0:
                    //going up
                    if (maze[r][c][1]){
                        pointer[1] = c+1;
                        face ++;
                    } else if(maze[r][c][0]) {
                        pointer[0] = r-1;
                    } else if (maze[r][c][3]) {
                        pointer[1] = c-1;
                        face+=3;
                    } else {
                        face++;
                    }       break;
                case 1:
                    //going east
                    if (maze[r][c][2]) {
                        pointer[0] = r+1;
                        face++;
                    } else if (maze[r][c][1]) {
                        pointer[1] = c+1;
                    } else if (maze[r][c][0]){
                        pointer[0] = r-1;
                        face+=3;
                    } else {
                        face++;
                    }       break;
                case 2:
                    //going south
                    if (maze[r][c][3]) {
                        pointer[1] = c-1;
                        face++;
                    } else if (maze[r][c][2]) {
                        pointer[0] = r+1;
                    } else if (maze[r][c][1]) {
                        pointer[1] = c+1;
                        face+=3;
                    } else {
                        face++;
                    }       break;
                case 3:
                    if (maze[r][c][0]) {
                        pointer[0] = r-1;
                        face++;
                    } else if (maze[r][c][3]) {
                        pointer[1] = c-1;
                    } else if (maze[r][c][2]) {
                        pointer[0] = r+1;
                        face+=3;
                    } else {
                        face++;
                    }       break;
                default:
                    System.out.println("face not the right number!");
                    break;
            }
        r = pointer[0];
        c = pointer[1];
        //System.out.println(face);
        face%=4;
        print1D(maze[r][c]);
        System.out.println(": " + pointer[0] + ", " + pointer[1] + ", " + rose[face%4]);
        if (((pointer[0] == maze.length -1) && maze[r][c][2])) {
                    System.out.println("Exit found! ^^^");
        return pointer;
        }
        }
        return pointer;
    }

    public static int[] go(byte[][] maze, int[] pointer, int face, char[] rose) {
        int r = pointer[0];
        int c = pointer[1];
        for(int i = 0; i <200; i++) {
        face = face % 4;
            switch (face) {
                case 0:
                    //going up
                    if (!directions(maze[r][c])[1]){
                        pointer[1] = c+1;
                        face ++;
                    } else if(!directions(maze[r][c])[0]) {
                        pointer[0] = r-1;
                    } else if (!directions(maze[r][c])[3]) {
                        pointer[1] = c-1;
                        face+=3;
                    } else {
                        face++;
                    }       break;
                case 1:
                    //going east
                    if (!directions(maze[r][c])[2]) {
                        pointer[0] = r+1;
                        face++;
                    } else if (!directions(maze[r][c])[1]) {
                        pointer[1] = c+1;
                    } else if (!directions(maze[r][c])[0]){
                        pointer[0] = r-1;
                        face+=3;
                    } else {
                        face++;
                    }       break;
                case 2:
                    //going south
                    if (!directions(maze[r][c])[3]) {
                        pointer[1] = c-1;
                        face++;
                    } else if (!directions(maze[r][c])[2]) {
                        pointer[0] = r+1;
                    } else if (!directions(maze[r][c])[1]) {
                        pointer[1] = c+1;
                        face+=3;
                    } else {
                        face++;
                    }       break;
                case 3:
                    if (!directions(maze[r][c])[0]) {
                        pointer[0] = r-1;
                        face++;
                    } else if (!directions(maze[r][c])[3]) {
                        pointer[1] = c-1;
                    } else if (!directions(maze[r][c])[2]) {
                        pointer[0] = r+1;
                        face+=3;
                    } else {
                        face++;
                    }       break;
                default:
                    System.out.println("face not the right number!");
                    break;
            }
        r = pointer[0];
        c = pointer[1];
        //System.out.println(face);
        face%=4;
        System.out.println(maze[r][c]+ ": " + pointer[0] + ", " + pointer[1] + ", " + rose[face%4]);
        if (((pointer[0] == maze.length -1) && !directions(maze[r][c])[2])) {
                    System.out.println("Exit found! ^^^");
        return pointer;
        }
        }
        return pointer;
    }
    //
    

    public static void print1D(boolean[] bools) {
        for(int i =0;  i<bools.length; i++) {
            if (bools[i]) {
                System.out.print("true \t");
            } else {
                System.out.print("false \t");
            }
        }
    }

    public static void print1D(int[] ints) {
        for(int i =0;  i<ints.length; i++) {
            System.out.print(ints[i]+ ", ");
        }
        System.out.println();
    }

    public static void print2DArray(byte[][] arr) {
        for (byte[] row:arr) {
            for (byte num:row) {
                System.out.print(num + "\t");
            }
            System.out.println();
        }
    }
}
