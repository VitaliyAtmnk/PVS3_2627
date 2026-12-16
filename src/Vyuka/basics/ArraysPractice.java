package Vyuka.basics;

import java.util.Arrays;

public class ArraysPractice {
    public static void main(String[] args) {
        int[] pole = {1, 2, 14, 5, 8, 23, 7};
        Arrays.sort(pole);
        System.out.println(Arrays.toString(pole));

        int lowest = pole[0];
        int highest = pole[pole.length - 1];
        System.out.println("Nejmensi: " + lowest + ", Nejvetsi: " + highest);

        int avgNumber = 0;
        for (int i = 0; i < pole.length; i++) {
            avgNumber += pole[i];
        }
        double avg = (double) avgNumber / pole.length;
        System.out.println("Prumer:" + avg);

        System.out.println("Suda cisla:");
        for (int i = 0; i < pole.length; i++) {
            if (pole[i] % 2 == 0){
                System.out.println(pole[i]);
            }
        }
    }
}
