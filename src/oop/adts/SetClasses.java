package oop.adts;

import java.util.*;

public class SetClasses {

    public static void main(String[] args) {
        Coordinates c1 = new Coordinates(5, 5);
        Coordinates c2 = new Coordinates(-5, 5);
        Coordinates c3 = new Coordinates(3, 5);
        Coordinates c4 = new Coordinates(5, 5);
        System.out.println(c1);
        Set<Coordinates> coordinates = new HashSet<>();
        coordinates.add(c1);
        coordinates.add(c2);
        coordinates.add(c3);
        coordinates.add(c4);
        System.out.println(coordinates);
        System.out.println("Jsou stejne? " + c4.equals(c1));
        List<Coordinates> coords = new ArrayList<>(coordinates);
        //uz z toho muzu cist
        System.out.println(coords.get(1));

    }

}

class Coordinates {
    int x, y;

    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "[x=" + x +
                ", y=" + y +
                "]";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Coordinates that = (Coordinates) o;
        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
