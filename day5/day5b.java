//[oct] [1->9] [*9] [*5] [/3] [6] [bksp] [9] [0->2]
import java.util.ArrayList;

public class day5b {
    public static void main(String[] args) {
        ArrayList<Long> nums = new ArrayList();
        System.out.println(oct((long)9) + "");
        long six = 6;
        ArrayList<Long> six1 = tryAll(six);
        ArrayList<Long> six2 = new ArrayList<>(0);
        for (int i = 0; i < six1.size(); i++) {
            //System.out.println(six1.get(i));
            ArrayList<Long> sixTemp = tryAll(six1.get(i));
            //System.out.println(sixTemp);
            for (int j = 0; j < sixTemp.size(); j ++) {
                if (sixTemp.get(j) > 0) {
                    six2.add(sixTemp.get(j));
                }
                //System.out.println(six2);
            }
        }
        for (int i = 0; i < six2.size(); i++) {
            if (!nums.contains(six2.get(i)) && six2.get(i) > 0) {
                nums.add(six2.get(i));
            }
        }

        long nine = 9;
        ArrayList<Long> nine1 = tryAll(nine);
        ArrayList<Long> nine2 = new ArrayList<>(0);
        for (int i = 0; i < nine1.size(); i++) {
            ArrayList<Long> nineTemp = tryAll(nine1.get(i));
            for (int j = 0; j < nineTemp.size(); j ++) {
                nine2.add(nineTemp.get(j));
            }
        }
        for (int i = 0; i < nine2.size(); i++) {
            if (!nums.contains(nine2.get(i)) && nine2.get(i) > 0) {
                nums.add(nine2.get(i));
            }
        }

        long two = 2;
        ArrayList<Long> two1 = tryAll(two);
        ArrayList<Long> two2 = new ArrayList<>(0);
        for (int i = 0; i < two1.size(); i++) {
            ArrayList<Long> twoTemp = tryAll(two1.get(i));
            for (int j = 0; j < twoTemp.size(); j ++) {
                two2.add(twoTemp.get(j));
            }
        }
        for (int i = 0; i < two2.size(); i++) {
            if (!nums.contains(two2.get(i)) && two2.get(i) > 0) {
                nums.add(two2.get(i));
            }
        }

        int total = 0;
        for (int i = 0; i < nums.size(); i++) {
            total += nums.get(i);
        }

        System.out.println(nums);
        System.out.println(total);
    }

    public static ArrayList<Long> tryAll(Long a) {
        ArrayList<Long> all = new ArrayList<>();
        //System.out.println(a);
        all.add(oct(a));
        all.add(append6(a));
        all.add(append9(a));
        all.add(over3(a));
        all.add(times5(a));
        all.add(times9(a));
        all.add(bksp(a));
        all.add(oneToNine(a));
        all.add(zeroToTwo(a));
        return all;
    }

    public static Long oct(Long a) {
        try {
            return Long.parseLong(Long.toOctalString(a));
        } catch (Exception e) {
            return (new Long(0));
        }
    }

    public static Long append9(Long a) {
        return (a*10+9);
    }

    public static Long append6(Long a) {
        return (a*10+6);
    }

    public static Long over3(Long a) {
        return a/3;
    }

    public static Long times5(Long a) {
        return a*5;
    }

    public static Long times9(Long a) {
        return a*9;
    }

    public static Long bksp(Long a) { //a -> str -> str minus last char -> Long
        try {
            return Long.parseLong(a.toString().substring(0,a.toString().length()-1));
        } catch (Exception e) {
            return (new Long(0));
        }
    }

    public static Long oneToNine(Long a) {
        String num = "" + a;
        String ans = "";
        for (int i = 0; i < num.length(); i++) {
            if (num.charAt(i) == '1') {
                ans += '9';
            } else {
                ans += num.charAt(i);
            }
        }
        return Long.parseLong(ans);
    }

    public static Long zeroToTwo(Long a) {
        String num = "" + a;
        String ans = "";
        for (int i = 0; i < num.length(); i++) {
            if (num.charAt(i) == '1') {
                ans += '9';
            } else {
                ans += num.charAt(i);
            }
        }
        return Long.parseLong(ans);
    }
}