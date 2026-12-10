//Seed: hrcqnwdf
//Password start: 1454
//Password length: 16

public class day8 {
    public static void main(String[] args) {
        String ans = "hrcqnwdf";
        for (int i = 1; ans.length() < 1470 ; i++) {
            ans += ans.substring((i-1),(2*i-1));
            System.out.println(ans);
        }
        System.out.println(ans.substring(1454, 1454+16));
    }
}
