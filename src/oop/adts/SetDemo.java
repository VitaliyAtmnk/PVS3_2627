package oop.adts;

import java.util.ArrayList;
import java.util.Collections;

public class SetDemo {

    public static void main(String[] args) {
        //vygeneruj 100 nahodnych cisel(0-150), at jsou unikatni
        ArrayList<Integer> numbers = new ArrayList<>();
        //naivne....
        for (int i = 0; i < 100; i++) {
            numbers.add((int) (Math.random() * 151));
        }
        Collections.sort(numbers);
        System.out.println(numbers);
        numbers.clear();

        //trochu lepe...
        for (int i = 0; i < 100; i++) {
            int randomNumber = (int) (Math.random() * 151);
            while (numbers.contains(randomNumber)) {
                randomNumber = (int) (Math.random() * 151);
            }
        }
        Collections.sort(numbers);
        System.out.println(numbers);
        System.out.println(numbers.size());
    }

}
