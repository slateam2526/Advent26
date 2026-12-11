public class day7 {
    public static void main(String[] args) {
        
    }

    public static boolean contains(String[][] arr, String str) {
        for (String[] strArr : arr) {
            for (String str1 : strArr) {
                if (str1.equals("str")){
                    return true;
                }
            }
        }
        return false;
    }
}