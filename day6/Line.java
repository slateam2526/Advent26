import java.util.ArrayList;
import java.util.Objects;
public class Line {
    private Integer first;
    private ArrayList<Integer> points;

    public Line(Integer f, ArrayList<Integer> p) {
        first = f;
        points = p;
    }

    public boolean contains(Integer num) {
        if (first == num) {
            return true;
        }
        for (Integer inte : points) {
            if (Objects.equals(inte, num)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsPoints(Integer num) {
        for (Integer inte : points) {
            if (Objects.equals(inte, num)) {
                return true;
            }
        }
        return false;
    }

    public boolean firstEquals(Integer num) {
        return (num.equals(first));
    }

    public ArrayList<Integer> getPoints() {
        return points;
    }

    public int getFirst() {
        return first;
    }
}