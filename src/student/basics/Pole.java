package student.basics;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;

public class Pole {
    public static void main(String[] args) {
        int[] pole = {1,5,7,5,8,2,4,5,4,54,4,14};
        Arrays.sort(pole);
        System.out.println(Arrays.toString(pole));
        System.out.println("minimum: " + pole[0]);
        System.out.println("maximum: " + pole[pole.length -1]);

        double avarage = 0.0;
        for (int i = 0; i < pole.length; i++) {
            avarage += pole[i];
        }
        avarage = avarage/pole.length;

        System.out.println("průměr: " + avarage );
        for (int i = 0; i < pole.length; i++) {
            if (i == 0) {
                System.out.print("sudá čísla: ");
            }
            if (pole[i] % 2 == 0) {
                System.out.print(pole[i]+", ");
            }

        }
        System.out.println("");

        HashSet sett = new HashSet<Integer>();
        Random dvacka = new Random();
        for (int i = 0; i < 25; i++) {
            sett.add(dvacka.nextInt(0, 21));
        }
        System.out.println(sett);
    }
}
